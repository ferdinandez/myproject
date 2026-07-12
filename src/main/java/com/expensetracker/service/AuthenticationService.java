package com.expensetracker.service;

import com.expensetracker.dao.UserDAO;
import com.expensetracker.model.User;
import com.expensetracker.util.PasswordUtil;

import java.time.LocalDateTime;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * Service for user authentication and session management.
 */
public class AuthenticationService {
    private static final Logger LOGGER = Logger.getLogger(AuthenticationService.class.getName());
    private static final int MAX_FAILED_ATTEMPTS = 5;
    private static final int LOCKOUT_DURATION_MINUTES = 15;
    private static final int SESSION_TIMEOUT_MINUTES = 30;
    
    private final UserDAO userDAO;
    private User currentUser;
    private LocalDateTime lastActivity;
    
    public AuthenticationService() {
        this.userDAO = new UserDAO();
    }
    
    /**
     * Authenticate user with username and password.
     * @param username username
     * @param password password
     * @return User object if successful, null if failed
     */
    public User login(String username, String password) {
        try {
            // Find user by username
            User user = userDAO.findByUsername(username);
            
            if (user == null) {
                LOGGER.warning("Login failed: User not found - " + username);
                return null;
            }
            
            // Check if account is locked
            if (isAccountLocked(user)) {
                LOGGER.warning("Login failed: Account locked - " + username);
                return null;
            }
            
            // Verify password
            boolean passwordValid = PasswordUtil.verifyPassword(password, 
                    user.getPasswordHash(), user.getSalt());
            
            if (!passwordValid) {
                handleFailedLogin(user);
                LOGGER.warning("Login failed: Invalid password - " + username);
                return null;
            }
            
            // Login successful
            handleSuccessfulLogin(user);
            currentUser = user;
            lastActivity = LocalDateTime.now();
            
            LOGGER.info("Login successful: " + username);
            return user;
            
        } catch (Exception e) {
            LOGGER.log(Level.SEVERE, "Login error for user: " + username, e);
            return null;
        }
    }
    
    /**
     * Register new user.
     * @param username username
     * @param password password
     * @return true if successful, false if username already exists
     */
    public boolean register(String username, String password) {
        try {
            // Check if username already exists
            User existingUser = userDAO.findByUsername(username);
            if (existingUser != null) {
                LOGGER.warning("Registration failed: Username already exists - " + username);
                return false;
            }
            
            // Generate salt and hash password
            String salt = PasswordUtil.generateSalt();
            String hashedPassword = PasswordUtil.hashPassword(password, salt);
            
            // Create new user
            User newUser = new User();
            newUser.setUsername(username);
            newUser.setPasswordHash(hashedPassword);
            newUser.setSalt(salt);
            newUser.setCreatedAt(LocalDateTime.now());
            newUser.setFailedLoginAttempts(0);
            newUser.setThemePreference("light");
            
            // Save user to database
            int userId = userDAO.save(newUser);
            
            if (userId > 0) {
                LOGGER.info("User registered successfully: " + username);
                return true;
            } else {
                LOGGER.warning("Registration failed: Database error - " + username);
                return false;
            }
            
        } catch (Exception e) {
            LOGGER.log(Level.SEVERE, "Registration error for user: " + username, e);
            return false;
        }
    }
    
    /**
     * Logout current user.
     */
    public void logout() {
        if (currentUser != null) {
            LOGGER.info("User logged out: " + currentUser.getUsername());
            currentUser = null;
            lastActivity = null;
        }
    }
    
    /**
     * Check if session is valid.
     * @return true if session is valid and not expired
     */
    public boolean isSessionValid() {
        if (currentUser == null || lastActivity == null) {
            return false;
        }
        
        // Check session timeout
        LocalDateTime now = LocalDateTime.now();
        long minutesSinceActivity = java.time.Duration.between(lastActivity, now).toMinutes();
        
        if (minutesSinceActivity > SESSION_TIMEOUT_MINUTES) {
            LOGGER.info("Session expired for user: " + currentUser.getUsername());
            logout();
            return false;
        }
        
        // Update last activity
        lastActivity = now;
        return true;
    }
    
    /**
     * Get current logged in user.
     * @return current User object or null
     */
    public User getCurrentUser() {
        return isSessionValid() ? currentUser : null;
    }
    
    /**
     * Update last activity timestamp.
     */
    public void updateActivity() {
        if (currentUser != null) {
            lastActivity = LocalDateTime.now();
        }
    }
    
    /**
     * Check if account is locked.
     * @param user User object
     * @return true if account is locked
     */
    private boolean isAccountLocked(User user) {
        if (user.getAccountLockedUntil() == null) {
            return false;
        }
        
        LocalDateTime now = LocalDateTime.now();
        
        // If lock period has passed, unlock account
        if (now.isAfter(user.getAccountLockedUntil())) {
            userDAO.resetFailedAttempts(user.getUsername());
            return false;
        }
        
        return true;
    }
    
    /**
     * Handle failed login attempt.
     * @param user User object
     */
    private void handleFailedLogin(User user) {
        userDAO.incrementFailedAttempts(user.getUsername());
        
        // Reload user to get updated failed attempts count
        user = userDAO.findByUsername(user.getUsername());
        
        if (user != null && user.getFailedLoginAttempts() >= MAX_FAILED_ATTEMPTS) {
            // Lock account
            LocalDateTime lockUntil = LocalDateTime.now().plusMinutes(LOCKOUT_DURATION_MINUTES);
            userDAO.lockAccount(user.getUsername(), lockUntil);
            LOGGER.warning("Account locked after " + MAX_FAILED_ATTEMPTS + 
                         " failed attempts: " + user.getUsername());
        }
    }
    
    /**
     * Handle successful login.
     * @param user User object
     */
    private void handleSuccessfulLogin(User user) {
        // Reset failed login attempts
        userDAO.resetFailedAttempts(user.getUsername());
        
        // Update last login timestamp
        userDAO.updateLastLogin(user.getId());
    }
    
    /**
     * Change password for current user.
     * @param oldPassword old password
     * @param newPassword new password
     * @return true if password changed successfully
     */
    public boolean changePassword(String oldPassword, String newPassword) {
        if (currentUser == null) {
            return false;
        }
        
        // Verify old password
        boolean oldPasswordValid = PasswordUtil.verifyPassword(oldPassword, 
                currentUser.getPasswordHash(), currentUser.getSalt());
        
        if (!oldPasswordValid) {
            LOGGER.warning("Password change failed: Invalid old password");
            return false;
        }
        
        // Generate new salt and hash
        String newSalt = PasswordUtil.generateSalt();
        String newHash = PasswordUtil.hashPassword(newPassword, newSalt);
        
        // Update user
        currentUser.setPasswordHash(newHash);
        currentUser.setSalt(newSalt);
        
        boolean updated = userDAO.update(currentUser);
        
        if (updated) {
            LOGGER.info("Password changed successfully for user: " + currentUser.getUsername());
        }
        
        return updated;
    }
    
    /**
     * Get remaining lockout time in minutes.
     * @param username username
     * @return remaining minutes, or 0 if not locked
     */
    public long getRemainingLockoutTime(String username) {
        User user = userDAO.findByUsername(username);
        
        if (user == null || user.getAccountLockedUntil() == null) {
            return 0;
        }
        
        LocalDateTime now = LocalDateTime.now();
        
        if (now.isAfter(user.getAccountLockedUntil())) {
            return 0;
        }
        
        return java.time.Duration.between(now, user.getAccountLockedUntil()).toMinutes();
    }
}