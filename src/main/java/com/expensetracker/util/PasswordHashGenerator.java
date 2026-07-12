package com.expensetracker.util;

/**
 * Utility to generate password hash for database initialization.
 */
public class PasswordHashGenerator {
    public static void main(String[] args) {
        String password = "admin123";
        String salt = "admin_salt_2024";
        
        String hash = PasswordUtil.hashPassword(password, salt);
        
        System.out.println("Password: " + password);
        System.out.println("Salt: " + salt);
        System.out.println("Hash: " + hash);
        System.out.println("\nSQL Insert:");
        System.out.println("INSERT INTO users (id, username, password_hash, salt, theme_preference)");
        System.out.println("VALUES (1, 'admin', '" + hash + "', '" + salt + "', 'light');");
    }
}
