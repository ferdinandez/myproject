package com.expensetracker.service;

import com.expensetracker.model.Transaction;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * Service for searching transactions using sequential search algorithm.
 */
public class SearchService {
    
    /**
     * Search transactions by title (case-insensitive substring match).
     */
    public List<Transaction> searchByTitle(List<Transaction> transactions, String searchTerm) {
        List<Transaction> results = new ArrayList<>();
        
        if (searchTerm == null || searchTerm.trim().isEmpty()) {
            return transactions;
        }
        
        String lowerSearchTerm = searchTerm.toLowerCase().trim();
        
        for (Transaction transaction : transactions) {
            if (transaction.getTitle().toLowerCase().contains(lowerSearchTerm)) {
                results.add(transaction);
            }
        }
        
        return results;
    }
    
    /**
     * Search transactions by category (exact match).
     */
    public List<Transaction> searchByCategory(List<Transaction> transactions, String category) {
        List<Transaction> results = new ArrayList<>();
        
        if (category == null || category.trim().isEmpty()) {
            return transactions;
        }
        
        for (Transaction transaction : transactions) {
            if (transaction.getCategory().equalsIgnoreCase(category.trim())) {
                results.add(transaction);
            }
        }
        
        return results;
    }
    
    /**
     * Search transactions by date range (inclusive).
     */
    public List<Transaction> searchByDateRange(List<Transaction> transactions, 
                                               LocalDate startDate, LocalDate endDate) {
        List<Transaction> results = new ArrayList<>();
        
        if (startDate == null || endDate == null) {
            return transactions;
        }
        
        for (Transaction transaction : transactions) {
            LocalDate transactionDate = transaction.getDate();
            if (!transactionDate.isBefore(startDate) && !transactionDate.isAfter(endDate)) {
                results.add(transaction);
            }
        }
        
        return results;
    }
    
    /**
     * Search with multiple criteria (AND logic).
     */
    public List<Transaction> searchByCriteria(List<Transaction> transactions, 
                                             String title, String category, 
                                             LocalDate startDate, LocalDate endDate) {
        List<Transaction> results = transactions;
        
        if (title != null && !title.trim().isEmpty()) {
            results = searchByTitle(results, title);
        }
        
        if (category != null && !category.trim().isEmpty()) {
            results = searchByCategory(results, category);
        }
        
        if (startDate != null && endDate != null) {
            results = searchByDateRange(results, startDate, endDate);
        }
        
        return results;
    }
}
