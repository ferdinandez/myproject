package com.expensetracker.service;

import com.expensetracker.dao.BudgetDAO;
import com.expensetracker.dao.TransactionDAO;
import com.expensetracker.model.Budget;
import com.expensetracker.model.Transaction;
import com.expensetracker.model.TransactionType;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;

/**
 * Service for budget management and alert system.
 */
public class BudgetService {
    private static final Logger LOGGER = Logger.getLogger(BudgetService.class.getName());
    private final BudgetDAO budgetDAO;
    private final TransactionDAO transactionDAO;
    
    public BudgetService() {
        this.budgetDAO = new BudgetDAO();
        this.transactionDAO = new TransactionDAO();
    }
    
    /**
     * Create new budget.
     */
    public int createBudget(Budget budget) {
        if (budget.getLimitAmount() <= 0) {
            LOGGER.warning("Invalid budget limit amount");
            return -1;
        }
        
        return budgetDAO.insert(budget);
    }
    
    /**
     * Update budget.
     */
    public boolean updateBudget(Budget budget) {
        return budgetDAO.update(budget);
    }
    
    /**
     * Delete budget.
     */
    public boolean deleteBudget(int budgetId) {
        return budgetDAO.delete(budgetId);
    }
    
    /**
     * Get all budgets for user.
     */
    public List<Budget> getBudgetsByUser(int userId) {
        return budgetDAO.findByUserId(userId);
    }
    
    /**
     * Get active budgets (current date within period).
     */
    public List<Budget> getActiveBudgets(int userId) {
        return budgetDAO.findActiveBudgets(userId);
    }
    
    /**
     * Check budget status for a category.
     */
    public BudgetStatus checkBudgetStatus(int userId, String category) {
        LocalDate today = LocalDate.now();
        Budget budget = budgetDAO.findByCategoryAndDate(userId, category, today);
        
        if (budget == null) {
            return new BudgetStatus(category, 0, 0, 0, AlertLevel.NONE);
        }
        
        // Calculate total spending for category in budget period
        List<Transaction> transactions = transactionDAO.findByUserIdAndDateRange(
            userId, budget.getPeriodStart(), budget.getPeriodEnd());
        
        double totalSpending = 0;
        for (Transaction transaction : transactions) {
            if (transaction.getType() == TransactionType.EXPENSE && 
                transaction.getCategory().equals(category)) {
                totalSpending += transaction.getAmount();
            }
        }
        
        double limitAmount = budget.getLimitAmount();
        double percentage = (totalSpending / limitAmount) * 100.0;
        
        AlertLevel alertLevel = AlertLevel.NONE;
        if (percentage >= 100.0) {
            alertLevel = AlertLevel.EXCEEDED;
        } else if (percentage >= 80.0) {
            alertLevel = AlertLevel.WARNING;
        }
        
        return new BudgetStatus(category, limitAmount, totalSpending, percentage, alertLevel);
    }
    
    /**
     * Check and trigger alerts for all active budgets.
     */
    public List<BudgetAlert> checkAndTriggerAlerts(int userId) {
        List<BudgetAlert> alerts = new ArrayList<>();
        List<Budget> activeBudgets = getActiveBudgets(userId);
        
        for (Budget budget : activeBudgets) {
            BudgetStatus status = checkBudgetStatus(userId, budget.getCategory());
            
            if (status.getAlertLevel() != AlertLevel.NONE) {
                BudgetAlert alert = new BudgetAlert(
                    budget.getCategory(),
                    status.getLimitAmount(),
                    status.getCurrentSpending(),
                    status.getPercentage(),
                    status.getAlertLevel()
                );
                alerts.add(alert);
                
                LOGGER.info("Budget alert: " + alert.getMessage());
            }
        }
        
        return alerts;
    }
    
    /**
     * Budget status data class.
     */
    public static class BudgetStatus {
        private final String category;
        private final double limitAmount;
        private final double currentSpending;
        private final double percentage;
        private final AlertLevel alertLevel;
        
        public BudgetStatus(String category, double limitAmount, double currentSpending, 
                          double percentage, AlertLevel alertLevel) {
            this.category = category;
            this.limitAmount = limitAmount;
            this.currentSpending = currentSpending;
            this.percentage = percentage;
            this.alertLevel = alertLevel;
        }
        
        public String getCategory() { return category; }
        public double getLimitAmount() { return limitAmount; }
        public double getCurrentSpending() { return currentSpending; }
        public double getPercentage() { return percentage; }
        public AlertLevel getAlertLevel() { return alertLevel; }
        public double getRemainingBudget() { return limitAmount - currentSpending; }
    }
    
    /**
     * Budget alert data class.
     */
    public static class BudgetAlert {
        private final String category;
        private final double limitAmount;
        private final double currentSpending;
        private final double percentage;
        private final AlertLevel alertLevel;
        
        public BudgetAlert(String category, double limitAmount, double currentSpending,
                         double percentage, AlertLevel alertLevel) {
            this.category = category;
            this.limitAmount = limitAmount;
            this.currentSpending = currentSpending;
            this.percentage = percentage;
            this.alertLevel = alertLevel;
        }
        
        public String getCategory() { return category; }
        public double getLimitAmount() { return limitAmount; }
        public double getCurrentSpending() { return currentSpending; }
        public double getPercentage() { return percentage; }
        public AlertLevel getAlertLevel() { return alertLevel; }
        
        public String getMessage() {
            if (alertLevel == AlertLevel.EXCEEDED) {
                return String.format("Budget EXCEEDED for %s: $%.2f / $%.2f (%.1f%%)",
                    category, currentSpending, limitAmount, percentage);
            } else {
                return String.format("Budget WARNING for %s: $%.2f / $%.2f (%.1f%%)",
                    category, currentSpending, limitAmount, percentage);
            }
        }
    }
    
    /**
     * Alert level enum.
     */
    public enum AlertLevel {
        NONE, WARNING, EXCEEDED
    }
}
