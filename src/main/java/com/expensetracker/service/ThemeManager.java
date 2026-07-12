package com.expensetracker.service;

import com.expensetracker.dao.UserDAO;
import com.expensetracker.model.User;
import com.formdev.flatlaf.FlatDarkLaf;
import com.formdev.flatlaf.FlatLightLaf;

import javax.swing.*;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * Singleton service for theme management (Light/Dark mode).
 */
public class ThemeManager {
    private static final Logger LOGGER = Logger.getLogger(ThemeManager.class.getName());
    private static ThemeManager instance;
    
    private String currentTheme = "light";
    private final UserDAO userDAO;
    
    private ThemeManager() {
        this.userDAO = new UserDAO();
    }
    
    /**
     * Get singleton instance.
     */
    public static synchronized ThemeManager getInstance() {
        if (instance == null) {
            instance = new ThemeManager();
        }
        return instance;
    }
    
    /**
     * Apply theme to application.
     * @param theme "light" or "dark"
     * @param mainFrame main application frame to update
     */
    public void applyTheme(String theme, JFrame mainFrame) {
        try {
            if ("dark".equalsIgnoreCase(theme)) {
                FlatDarkLaf.setup();
                currentTheme = "dark";
            } else {
                FlatLightLaf.setup();
                currentTheme = "light";
            }
            
            // Update all UI components
            if (mainFrame != null) {
                SwingUtilities.updateComponentTreeUI(mainFrame);
                mainFrame.repaint();
            }
            
            LOGGER.info("Theme applied: " + currentTheme);
            
        } catch (Exception e) {
            LOGGER.log(Level.SEVERE, "Error applying theme: " + theme, e);
        }
    }
    
    /**
     * Get current theme.
     * @return "light" or "dark"
     */
    public String getCurrentTheme() {
        return currentTheme;
    }
    
    /**
     * Toggle between light and dark theme.
     * @param mainFrame main application frame
     */
    public void toggleTheme(JFrame mainFrame) {
        String newTheme = currentTheme.equals("light") ? "dark" : "light";
        applyTheme(newTheme, mainFrame);
    }
    
    /**
     * Load theme preference for user from database.
     * @param userId user ID
     */
    public void loadUserThemePreference(int userId) {
        User user = userDAO.findById(userId);
        if (user != null && user.getThemePreference() != null) {
            currentTheme = user.getThemePreference();
            LOGGER.info("Loaded theme preference for user: " + currentTheme);
        }
    }
    
    /**
     * Save theme preference for user to database.
     * @param userId user ID
     * @param theme theme to save
     */
    public void saveUserThemePreference(int userId, String theme) {
        User user = userDAO.findById(userId);
        if (user != null) {
            user.setThemePreference(theme);
            userDAO.update(user);
            LOGGER.info("Saved theme preference: " + theme);
        }
    }
    
    /**
     * Apply saved theme preference and update UI.
     * @param userId user ID
     * @param mainFrame main application frame
     */
    public void applyUserThemePreference(int userId, JFrame mainFrame) {
        loadUserThemePreference(userId);
        applyTheme(currentTheme, mainFrame);
    }
}
