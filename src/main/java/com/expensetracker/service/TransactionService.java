package com.expensetracker.service;

import com.expensetracker.dao.TransactionDAO;
import com.expensetracker.model.Transaction;
import com.expensetracker.model.TransactionType;
import com.expensetracker.util.ValidationUtil;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * Service for transaction management with validation.
 */
public class TransactionService {
    private static final Logger LOGGER = Logger.getLogger(TransactionService.class.getName());
    private final TransactionDAO transactionDAO;
    
    public TransactionService() {
        this.transactionDAO = new TransactionDAO();
    }
    
    /**
     * Create new transaction with validation.
     * @param transaction Transaction object
     * @return transaction ID if successful, -1 if failed
     * @throws ValidationException if validation fails
     */
    public int createTransaction(Transaction transaction) throws ValidationException {
        // Validate transaction
        validateTransaction(transaction);
        
        // Insert transaction
        int transactionId = transactionDAO.insert(transaction);
        
        if (transactionId > 0) {
            LOGGER.info("Transaction created: " + transactionId + " - " + transaction.getTitle());
        } else {
            LOGGER.warning("Failed to create transaction: " + transaction.getTitle());
        }
        
        return transactionId;
    }
    
    /**
     * Update existing transaction with validation.
     * @param transaction Transaction object
     * @return true if update successful
     * @throws ValidationException if validation fails
     */
    public boolean updateTransaction(Transaction transaction) throws ValidationException {
        // Validate transaction
        validateTransaction(transaction);
        
        // Check if transaction exists
        Transaction existing = transactionDAO.findById(transaction.getId());
        if (existing == null) {
            throw new ValidationException("Transaction not found with ID: " + transaction.getId());
        }
        
        // Update transaction
        boolean updated = transactionDAO.update(transaction);
        
        if (updated) {
            LOGGER.info("Transaction updated: " + transaction.getId());
        }
        
        return updated;
    }
    
    /**
     * Delete transaction by ID.
     * @param id transaction ID
     * @return true if delete successful
     */
    public boolean deleteTransaction(int id) {
        Transaction transaction = transactionDAO.findById(id);
        
        if (transaction == null) {
            LOGGER.warning("Cannot delete: Transaction not found with ID: " + id);
            return false;
        }
        
        boolean deleted = transactionDAO.delete(id);
        
        if (deleted) {
            LOGGER.info("Transaction deleted: " + id);
        }
        
        return deleted;
    }
    
    /**
     * Get transaction by ID.
     * @param id transaction ID
     * @return Transaction object or null
     */
    public Transaction getTransactionById(int id) {
        return transactionDAO.findById(id);
    }
    
    /**
     * Get all transactions for a user.
     * @param userId user ID
     * @return List of transactions
     */
    public List<Transaction> getAllTransactionsByUser(int userId) {
        return transactionDAO.findByUserId(userId);
    }
    
    /**
     * Get transactions by user and date range.
     * @param userId user ID
     * @param startDate start date
     * @param endDate end date
     * @return List of transactions
     */
    public List<Transaction> getTransactionsByDateRange(int userId, LocalDate startDate, LocalDate endDate) {
        if (!ValidationUtil.isValidDateRange(startDate, endDate)) {
            LOGGER.warning("Invalid date range: " + startDate + " to " + endDate);
            return new ArrayList<>();
        }
        
        return transactionDAO.findByUserIdAndDateRange(userId, startDate, endDate);
    }
    
    /**
     * Get transactions by user and type.
     * @param userId user ID
     * @param type transaction type
     * @return List of transactions
     */
    public List<Transaction> getTransactionsByType(int userId, TransactionType type) {
        return transactionDAO.findByUserIdAndType(userId, type);
    }
    
    /**
     * Calculate total income for user.
     * @param userId user ID
     * @return total income amount
     */
    public double getTotalIncome(int userId) {
        return transactionDAO.getTotalByType(userId, TransactionType.INCOME);
    }
    
    /**
     * Calculate total expense for user.
     * @param userId user ID
     * @return total expense amount
     */
    public double getTotalExpense(int userId) {
        return transactionDAO.getTotalByType(userId, TransactionType.EXPENSE);
    }
    
    /**
     * Calculate balance for user.
     * @param userId user ID
     * @return balance (income - expense)
     */
    public double getBalance(int userId) {
        double income = getTotalIncome(userId);
        double expense = getTotalExpense(userId);
        return income - expense;
    }
    
    /**
     * Get transaction count for user.
     * @param userId user ID
     * @return transaction count
     */
    public int getTransactionCount(int userId) {
        return transactionDAO.getTransactionCount(userId);
    }
    
    /**
     * Validate transaction data.
     * @param transaction Transaction object
     * @throws ValidationException if validation fails
     */
    public void validateTransaction(Transaction transaction) throws ValidationException {
        List<String> errors = new ArrayList<>();
        
        // Validate title
        if (!ValidationUtil.isValidTitle(transaction.getTitle())) {
            errors.add(ValidationUtil.getTitleErrorMessage());
        }
        
        // Validate amount
        if (!ValidationUtil.isValidAmount(transaction.getAmount())) {
            errors.add(ValidationUtil.getAmountErrorMessage());
        }
        
        // Validate category
        if (!ValidationUtil.isValidCategory(transaction.getCategory())) {
            errors.add("Category is required");
        }
        
        // Validate date
        if (!ValidationUtil.isValidDate(transaction.getDate())) {
            errors.add("Date cannot be in the future");
        }
        
        // Validate description
        if (!ValidationUtil.isValidDescription(transaction.getDescription())) {
            errors.add(ValidationUtil.getDescriptionErrorMessage());
        }
        
        // Validate type
        if (transaction.getType() == null) {
            errors.add("Transaction type is required");
        }
        
        if (!errors.isEmpty()) {
            throw new ValidationException(String.join("\n", errors));
        }
    }
    
    /**
     * Custom exception for validation errors.
     */
    public static class ValidationException extends Exception {
        public ValidationException(String message) {
            super(message);
        }
    }
}
