package com.expensetracker.util;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

/**
 * Utility class for date operations.
 */
public class DateUtil {
    
    public static final DateTimeFormatter DEFAULT_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd");
    public static final DateTimeFormatter DISPLAY_FORMATTER = DateTimeFormatter.ofPattern("dd/MM/yyyy");
    
    /**
     * Parse date string to LocalDate.
     * @param dateStr date string in format yyyy-MM-dd
     * @return LocalDate object
     * @throws DateTimeParseException if parsing fails
     */
    public static LocalDate parseDate(String dateStr) throws DateTimeParseException {
        return LocalDate.parse(dateStr, DEFAULT_FORMATTER);
    }
    
    /**
     * Format date to string (yyyy-MM-dd).
     * @param date LocalDate object
     * @return formatted date string
     */
    public static String formatDate(LocalDate date) {
        if (date == null) {
            return "";
        }
        return date.format(DEFAULT_FORMATTER);
    }
    
    /**
     * Format date for display (dd/MM/yyyy).
     * @param date LocalDate object
     * @return formatted date string
     */
    public static String formatDateForDisplay(LocalDate date) {
        if (date == null) {
            return "";
        }
        return date.format(DISPLAY_FORMATTER);
    }
    
    /**
     * Check if date is within range (inclusive).
     * @param date date to check
     * @param start range start
     * @param end range end
     * @return true if date is within range
     */
    public static boolean isWithinRange(LocalDate date, LocalDate start, LocalDate end) {
        if (date == null || start == null || end == null) {
            return false;
        }
        return !date.isBefore(start) && !date.isAfter(end);
    }
    
    /**
     * Get start of current month.
     * @return first day of current month
     */
    public static LocalDate getStartOfMonth() {
        return LocalDate.now().withDayOfMonth(1);
    }
    
    /**
     * Get end of current month.
     * @return last day of current month
     */
    public static LocalDate getEndOfMonth() {
        LocalDate now = LocalDate.now();
        return now.withDayOfMonth(now.lengthOfMonth());
    }
    
    /**
     * Get start of current year.
     * @return first day of current year
     */
    public static LocalDate getStartOfYear() {
        return LocalDate.now().withDayOfYear(1);
    }
    
    /**
     * Get end of current year.
     * @return last day of current year
     */
    public static LocalDate getEndOfYear() {
        return LocalDate.now().withDayOfYear(LocalDate.now().lengthOfYear());
    }
}
