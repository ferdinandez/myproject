package com.expensetracker.service;

import com.expensetracker.model.Transaction;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/**
 * Service for sorting transactions.
 */
public class SortService {
    
    public enum SortOrder {
        ASCENDING, DESCENDING
    }
    
    /**
     * Sort by amount using Collections.sort().
     */
    public List<Transaction> sortByAmount(List<Transaction> transactions, SortOrder order) {
        List<Transaction> sorted = new ArrayList<>(transactions);
        
        Collections.sort(sorted, new Comparator<Transaction>() {
            @Override
            public int compare(Transaction t1, Transaction t2) {
                int result = Double.compare(t1.getAmount(), t2.getAmount());
                return order == SortOrder.DESCENDING ? -result : result;
            }
        });
        
        return sorted;
    }
    
    /**
     * Sort by date using Collections.sort().
     */
    public List<Transaction> sortByDate(List<Transaction> transactions, SortOrder order) {
        List<Transaction> sorted = new ArrayList<>(transactions);
        
        Collections.sort(sorted, new Comparator<Transaction>() {
            @Override
            public int compare(Transaction t1, Transaction t2) {
                int result = t1.getDate().compareTo(t2.getDate());
                return order == SortOrder.DESCENDING ? -result : result;
            }
        });
        
        return sorted;
    }
    
    /**
     * Sort by title using Collections.sort().
     */
    public List<Transaction> sortByTitle(List<Transaction> transactions, SortOrder order) {
        List<Transaction> sorted = new ArrayList<>(transactions);
        
        Collections.sort(sorted, new Comparator<Transaction>() {
            @Override
            public int compare(Transaction t1, Transaction t2) {
                int result = t1.getTitle().compareToIgnoreCase(t2.getTitle());
                return order == SortOrder.DESCENDING ? -result : result;
            }
        });
        
        return sorted;
    }
    
    /**
     * Bubble sort implementation (for educational/demonstration purposes).
     */
    public List<Transaction> bubbleSortByAmount(List<Transaction> transactions, SortOrder order) {
        List<Transaction> sorted = new ArrayList<>(transactions);
        int n = sorted.size();
        
        for (int i = 0; i < n - 1; i++) {
            boolean swapped = false;
            
            for (int j = 0; j < n - i - 1; j++) {
                boolean shouldSwap = false;
                
                if (order == SortOrder.ASCENDING) {
                    shouldSwap = sorted.get(j).getAmount() > sorted.get(j + 1).getAmount();
                } else {
                    shouldSwap = sorted.get(j).getAmount() < sorted.get(j + 1).getAmount();
                }
                
                if (shouldSwap) {
                    Transaction temp = sorted.get(j);
                    sorted.set(j, sorted.get(j + 1));
                    sorted.set(j + 1, temp);
                    swapped = true;
                }
            }
            
            if (!swapped) {
                break; // Already sorted
            }
        }
        
        return sorted;
    }
}
