package com.expensetracker;

import com.expensetracker.ui.LoginFrame;
import com.expensetracker.util.DatabaseManager;
import com.formdev.flatlaf.FlatLightLaf;

import javax.swing.*;
import java.awt.*;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * Main entry point for Smart Expense Tracker application.
 * Initializes the database, theme, and displays the login screen.
 * 
 * @author Ferdinand Wahyudha
 * @version 1.0.0
 */
public class Main {
    private static final Logger LOGGER = Logger.getLogger(Main.class.getName());
    
    public static void main(String[] args) {
        // Set uncaught exception handler
        Thread.setDefaultUncaughtExceptionHandler((thread, throwable) -> {
            LOGGER.log(Level.SEVERE, "Uncaught exception in thread " + thread.getName(), throwable);
            JOptionPane.showMessageDialog(null,
                    "An unexpected error occurred: " + throwable.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
        });
        
        // Run on Event Dispatch Thread
        SwingUtilities.invokeLater(() -> {
            try {
                // Initialize FlatLaf theme
                FlatLightLaf.setup();
                
                // Set application-wide UI properties
                UIManager.put("Button.arc", 10);
                UIManager.put("Component.arc", 10);
                UIManager.put("TextComponent.arc", 10);
                
                // Show splash screen (optional)
                showSplashScreen();
                
                // Initialize database
                LOGGER.info("Initializing database...");
                DatabaseManager.getInstance().initializeDatabase();
                LOGGER.info("Database initialized successfully");
                
                // Close splash screen
                closeSplashScreen();
                
                // Show login frame
                LOGGER.info("Starting application...");
                LoginFrame loginFrame = new LoginFrame();
                loginFrame.setVisible(true);
                
            } catch (Exception e) {
                LOGGER.log(Level.SEVERE, "Failed to start application", e);
                JOptionPane.showMessageDialog(null,
                        "Failed to start application: " + e.getMessage(),
                        "Startup Error",
                        JOptionPane.ERROR_MESSAGE);
                System.exit(1);
            }
        });
    }
    
    private static JWindow splashScreen;
    
    private static void showSplashScreen() {
        splashScreen = new JWindow();
        JPanel content = new JPanel(new BorderLayout());
        content.setBackground(new Color(70, 130, 180));
        content.setBorder(BorderFactory.createLineBorder(Color.DARK_GRAY, 2));
        
        JLabel titleLabel = new JLabel("Smart Expense Tracker", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 24));
        titleLabel.setForeground(Color.WHITE);
        
        JLabel versionLabel = new JLabel("Version 1.0.0", SwingConstants.CENTER);
        versionLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        versionLabel.setForeground(Color.WHITE);
        
        JLabel loadingLabel = new JLabel("Loading...", SwingConstants.CENTER);
        loadingLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        loadingLabel.setForeground(Color.WHITE);
        
        content.add(titleLabel, BorderLayout.NORTH);
        content.add(versionLabel, BorderLayout.CENTER);
        content.add(loadingLabel, BorderLayout.SOUTH);
        
        splashScreen.setContentPane(content);
        splashScreen.setSize(400, 200);
        splashScreen.setLocationRelativeTo(null);
        splashScreen.setVisible(true);
    }
    
    private static void closeSplashScreen() {
        if (splashScreen != null) {
            splashScreen.setVisible(false);
            splashScreen.dispose();
        }
    }
}
