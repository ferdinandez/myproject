package com.expensetracker.util;

import java.time.LocalDate;

/**
 * Utility class for input validation.
 */
public class ValidationUtil {
    
    // Validation constants
    public static final double MIN_AMOUNT = 0.01;
    public static final double MAX_AMOUNT = 999999999.99;
    public static final int MIN_TITLE_LENGTH = 1;
    public static final int MAX_TITLE_LENGTH = 200;
    public static final int MAX_DESCRIPTION_LENGTH = 1000;
    public static final int MIN_USERNAME_LENGTH = 3;
    public static final int MAX_USERNAME_LENGTH = 50;
    public static final int MIN_PASSWORD_LENGTH = 8;
    public static final int MAX_PASSWORD_LENGTH = 128;
    public static final int MIN_SAVINGS_NAME_LENGTH = 1;
    public static final int MAX_SAVINGS_NAME_LENGTH = 100;
    
    /**
     * Validate transaction amount.
     * @param amount amount to validate
     * @return true if amount is valid
     */
    public static boolean isValidAmount(double amount) {
        return amount >= MIN_AMOUNT && amount <= MAX_AMOUNT;
    }
    
    /**
     * Validate amount with max 2 decimal places.
     * @param amountStr amount string
     * @return true if valid format
     */
    public static boolean isValidAmountFormat(String amountStr) {
        try {
            double amount = Double.parseDouble(amountStr);
            
            // Check range
            if (!isValidAmount(amount)) {
                return false;
            }
            
            // Check decimal places
            String[] parts = amountStr.split("\\.");
            if (parts.length == 2 && parts[1].length() > 2) {
                return false;
            }
            
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }
    
    /**
     * Validate transaction title.
     * @param title title to validate
     * @return true if title is valid
     */
    public static boolean isValidTitle(String title) {
        if (title == null || title.trim().isEmpty()) {
            return false;
        }
        int length = title.trim().length();
        return length >= MIN_TITLE_LENGTH && length <= MAX_TITLE_LENGTH;
    }
    
    /**
     * Validate description.
     * @param description description to validate
     * @return true if description is valid
     */
    public static boolean isValidDescription(String description) {
        if (description == null) {
            return true; // Description is optional
        }
        return description.length() <= MAX_DESCRIPTION_LENGTH;
    }
    
    /**
     * Validate date (not in future).
     * @param date date to validate
     * @return true if date is valid
     */
    public static boolean isValidDate(LocalDate date) {
        if (date == null) {
            return false;
        }
        return !date.isAfter(LocalDate.now());
    }
    
    /**
     * Validate username.
     * @param username username to validate
     * @return true if username is valid
     */
    public static boolean isValidUsername(String username) {
        if (username == null || username.trim().isEmpty()) {
            return false;
        }
        int length = username.trim().length();
        return length >= MIN_USERNAME_LENGTH && length <= MAX_USERNAME_LENGTH;
    }
    
    /**
     * Validate password length.
     * @param password password to validate
     * @return true if password is valid
     */
    public static boolean isValidPassword(String password) {
        if (password == null) {
            return false;
        }
        int length = password.length();
        return length >= MIN_PASSWORD_LENGTH && length <= MAX_PASSWORD_LENGTH;
    }
    
    /**
     * Validate savings target name.
     * @param name name to validate
     * @return true if name is valid
     */
    public static boolean isValidSavingsName(String name) {
        if (name == null || name.trim().isEmpty()) {
            return false;
        }
        int length = name.trim().length();
        return length >= MIN_SAVINGS_NAME_LENGTH && length <= MAX_SAVINGS_NAME_LENGTH;
    }
    
    /**
     * Validate date range (start before end).
     * @param start start date
     * @param end end date
     * @return true if range is valid
     */
    public static boolean isValidDateRange(LocalDate start, LocalDate end) {
        if (start == null || end == null) {
            return false;
        }
        return !start.isAfter(end);
    }
    
    /**
     * Validate category is not empty.
     * @param category category to validate
     * @return true if category is valid
     */
    public static boolean isValidCategory(String category) {
        return category != null && !category.trim().isEmpty();
    }
    
    /**
     * Get validation error message for amount.
     * @return error message
     */
    public static String getAmountErrorMessage() {
        return String.format("Amount must be between %.2f and %.2f with max 2 decimal places", 
                           MIN_AMOUNT, MAX_AMOUNT);
    }
    
    /**
     * Get validation error message for title.
     * @return error message
     */
    public static String getTitleErrorMessage() {
        return String.format("Title must be between %d and %d characters", 
                           MIN_TITLE_LENGTH, MAX_TITLE_LENGTH);
    }
    
    /**
     * Get validation error message for description.
     * @return error message
     */
    public static String getDescriptionErrorMessage() {
        return String.format("Description must not exceed %d characters", MAX_DESCRIPTION_LENGTH);
    }
}
