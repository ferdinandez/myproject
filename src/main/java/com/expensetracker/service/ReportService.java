package com.expensetracker.service;

import com.expensetracker.dao.TransactionDAO;
import com.expensetracker.model.Transaction;
import com.expensetracker.model.TransactionType;

import java.time.LocalDate;
import java.util.*;
import java.util.logging.Logger;

/**
 * Service for generating financial reports.
 */
public class ReportService {
    private static final Logger LOGGER = Logger.getLogger(ReportService.class.getName());
    private final TransactionDAO transactionDAO;
    
    public ReportService() {
        this.transactionDAO = new TransactionDAO();
    }
    
    /**
     * Generate financial report for date range.
     */
    public FinancialReport generateReport(int userId, LocalDate startDate, LocalDate endDate) {
        if (startDate.isAfter(endDate)) {
            throw new IllegalArgumentException("Start date must be before or equal to end date");
        }
        
        List<Transaction> transactions = transactionDAO.findByUserIdAndDateRange(userId, startDate, endDate);
        
        double totalIncome = 0;
        double totalExpense = 0;
        Map<String, Double> categoryBreakdown = new HashMap<>();
        
        for (Transaction transaction : transactions) {
            if (transaction.getType() == TransactionType.INCOME) {
                totalIncome += transaction.getAmount();
            } else {
                totalExpense += transaction.getAmount();
                
                // Category breakdown for expenses
                String category = transaction.getCategory();
                categoryBreakdown.put(category, 
                    categoryBreakdown.getOrDefault(category, 0.0) + transaction.getAmount());
            }
        }
        
        double balance = totalIncome - totalExpense;
        
        FinancialReport report = new FinancialReport();
        report.setStartDate(startDate);
        report.setEndDate(endDate);
        report.setTotalIncome(totalIncome);
        report.setTotalExpense(totalExpense);
        report.setBalance(balance);
        report.setTransactionCount(transactions.size());
        report.setCategoryBreakdown(categoryBreakdown);
        
        LOGGER.info("Report generated for period: " + startDate + " to " + endDate);
        
        return report;
    }
    
    /**
     * Get category breakdown with percentages.
     */
    public Map<String, Double> getCategoryBreakdownWithPercentages(int userId, 
                                                                   LocalDate startDate, 
                                                                   LocalDate endDate) {
        List<Transaction> transactions = transactionDAO.findByUserIdAndDateRange(userId, startDate, endDate);
        
        Map<String, Double> categoryTotals = new HashMap<>();
        double totalExpense = 0;
        
        for (Transaction transaction : transactions) {
            if (transaction.getType() == TransactionType.EXPENSE) {
                String category = transaction.getCategory();
                double amount = transaction.getAmount();
                categoryTotals.put(category, categoryTotals.getOrDefault(category, 0.0) + amount);
                totalExpense += amount;
            }
        }
        
        // Calculate percentages
        Map<String, Double> percentages = new HashMap<>();
        for (Map.Entry<String, Double> entry : categoryTotals.entrySet()) {
            double percentage = (entry.getValue() / totalExpense) * 100.0;
            percentages.put(entry.getKey(), Math.round(percentage * 10.0) / 10.0); // 1 decimal place
        }
        
        return percentages;
    }
    
    /**
     * Get category breakdown (amounts only).
     */
    public Map<String, Double> getCategoryBreakdown(int userId, LocalDate startDate, LocalDate endDate) {
        List<Transaction> transactions = transactionDAO.findByUserIdAndDateRange(userId, startDate, endDate);
        
        Map<String, Double> categoryTotals = new HashMap<>();
        
        for (Transaction transaction : transactions) {
            if (transaction.getType() == TransactionType.EXPENSE) {
                String category = transaction.getCategory();
                double amount = transaction.getAmount();
                categoryTotals.put(category, categoryTotals.getOrDefault(category, 0.0) + amount);
            }
        }
        
        return categoryTotals;
    }
    
    /**
     * Financial report data class.
     */
    public static class FinancialReport {
        private LocalDate startDate;
        private LocalDate endDate;
        private double totalIncome;
        private double totalExpense;
        private double balance;
        private int transactionCount;
        private Map<String, Double> categoryBreakdown;
        
        // Getters and setters
        public LocalDate getStartDate() { return startDate; }
        public void setStartDate(LocalDate startDate) { this.startDate = startDate; }
        
        public LocalDate getEndDate() { return endDate; }
        public void setEndDate(LocalDate endDate) { this.endDate = endDate; }
        
        public double getTotalIncome() { return totalIncome; }
        public void setTotalIncome(double totalIncome) { this.totalIncome = totalIncome; }
        
        public double getTotalExpense() { return totalExpense; }
        public void setTotalExpense(double totalExpense) { this.totalExpense = totalExpense; }
        
        public double getBalance() { return balance; }
        public void setBalance(double balance) { this.balance = balance; }
        
        public int getTransactionCount() { return transactionCount; }
        public void setTransactionCount(int count) { this.transactionCount = count; }
        
        public Map<String, Double> getCategoryBreakdown() { return categoryBreakdown; }
        public void setCategoryBreakdown(Map<String, Double> breakdown) { 
            this.categoryBreakdown = breakdown; 
        }
    }
}
