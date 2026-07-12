package com.expensetracker.dao;

import com.expensetracker.model.User;
import com.expensetracker.util.DatabaseManager;

import java.sql.*;
import java.time.LocalDateTime;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * Data Access Object for User entity.
 * Handles all database operations related to users.
 */
public class UserDAO {
    private static final Logger LOGGER = Logger.getLogger(UserDAO.class.getName());
    
    /**
     * Find user by username.
     * @param username username to search
     * @return User object or null if not found
     */
    public User findByUsername(String username) {
        String sql = "SELECT * FROM users WHERE username = ?";
        
        try (Connection conn = DatabaseManager.getInstance().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, username);
            ResultSet rs = stmt.executeQuery();
            
            if (rs.next()) {
                return extractUserFromResultSet(rs);
            }
            
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Error finding user by username: " + username, e);
        }
        
        return null;
    }
    
    /**
     * Find user by ID.
     * @param id user ID
     * @return User object or null if not found
     */
    public User findById(int id) {
        String sql = "SELECT * FROM users WHERE id = ?";
        
        try (Connection conn = DatabaseManager.getInstance().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();
            
            if (rs.next()) {
                return extractUserFromResultSet(rs);
            }
            
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Error finding user by ID: " + id, e);
        }
        
        return null;
    }
    
    /**
     * Save new user to database.
     * @param user User object to save
     * @return generated user ID, or -1 if failed
     */
    public int save(User user) {
        String sql = "INSERT INTO users (username, password_hash, salt, created_at, theme_preference) " +
                    "VALUES (?, ?, ?, ?, ?)";
        
        try (Connection conn = DatabaseManager.getInstance().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            
            stmt.setString(1, user.getUsername());
            stmt.setString(2, user.getPasswordHash());
            stmt.setString(3, user.getSalt());
            stmt.setTimestamp(4, Timestamp.valueOf(LocalDateTime.now()));
            stmt.setString(5, user.getThemePreference());
            
            int affectedRows = stmt.executeUpdate();
            
            if (affectedRows > 0) {
                ResultSet generatedKeys = stmt.getGeneratedKeys();
                if (generatedKeys.next()) {
                    int userId = generatedKeys.getInt(1);
                    user.setId(userId);
                    LOGGER.info("User saved successfully with ID: " + userId);
                    return userId;
                }
            }
            
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Error saving user: " + user.getUsername(), e);
        }
        
        return -1;
    }
    
    /**
     * Update existing user.
     * @param user User object with updated data
     * @return true if update successful
     */
    public boolean update(User user) {
        String sql = "UPDATE users SET username = ?, password_hash = ?, salt = ?, " +
                    "last_login = ?, failed_login_attempts = ?, account_locked_until = ?, " +
                    "theme_preference = ? WHERE id = ?";
        
        try (Connection conn = DatabaseManager.getInstance().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, user.getUsername());
            stmt.setString(2, user.getPasswordHash());
            stmt.setString(3, user.getSalt());
            
            if (user.getLastLogin() != null) {
                stmt.setTimestamp(4, Timestamp.valueOf(user.getLastLogin()));
            } else {
                stmt.setNull(4, Types.TIMESTAMP);
            }
            
            stmt.setInt(5, user.getFailedLoginAttempts());
            
            if (user.getAccountLockedUntil() != null) {
                stmt.setTimestamp(6, Timestamp.valueOf(user.getAccountLockedUntil()));
            } else {
                stmt.setNull(6, Types.TIMESTAMP);
            }
            
            stmt.setString(7, user.getThemePreference());
            stmt.setInt(8, user.getId());
            
            int affectedRows = stmt.executeUpdate();
            
            if (affectedRows > 0) {
                LOGGER.info("User updated successfully: " + user.getUsername());
                return true;
            }
            
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Error updating user: " + user.getUsername(), e);
        }
        
        return false;
    }
    
    /**
     * Increment failed login attempts for user.
     * @param username username
     * @return true if update successful
     */
    public boolean incrementFailedAttempts(String username) {
        String sql = "UPDATE users SET failed_login_attempts = failed_login_attempts + 1 " +
                    "WHERE username = ?";
        
        try (Connection conn = DatabaseManager.getInstance().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, username);
            int affectedRows = stmt.executeUpdate();
            
            if (affectedRows > 0) {
                LOGGER.info("Incremented failed attempts for user: " + username);
                return true;
            }
            
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Error incrementing failed attempts: " + username, e);
        }
        
        return false;
    }
    
    /**
     * Reset failed login attempts to zero.
     * @param username username
     * @return true if update successful
     */
    public boolean resetFailedAttempts(String username) {
        String sql = "UPDATE users SET failed_login_attempts = 0, account_locked_until = NULL " +
                    "WHERE username = ?";
        
        try (Connection conn = DatabaseManager.getInstance().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, username);
            int affectedRows = stmt.executeUpdate();
            
            if (affectedRows > 0) {
                LOGGER.info("Reset failed attempts for user: " + username);
                return true;
            }
            
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Error resetting failed attempts: " + username, e);
        }
        
        return false;
    }
    
    /**
     * Lock user account until specified time.
     * @param username username
     * @param lockUntil lock until this time
     * @return true if update successful
     */
    public boolean lockAccount(String username, LocalDateTime lockUntil) {
        String sql = "UPDATE users SET account_locked_until = ? WHERE username = ?";
        
        try (Connection conn = DatabaseManager.getInstance().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setTimestamp(1, Timestamp.valueOf(lockUntil));
            stmt.setString(2, username);
            
            int affectedRows = stmt.executeUpdate();
            
            if (affectedRows > 0) {
                LOGGER.info("Account locked for user: " + username + " until " + lockUntil);
                return true;
            }
            
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Error locking account: " + username, e);
        }
        
        return false;
    }
    
    /**
     * Update last login timestamp.
     * @param userId user ID
     * @return true if update successful
     */
    public boolean updateLastLogin(int userId) {
        String sql = "UPDATE users SET last_login = ? WHERE id = ?";
        
        try (Connection conn = DatabaseManager.getInstance().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setTimestamp(1, Timestamp.valueOf(LocalDateTime.now()));
            stmt.setInt(2, userId);
            
            int affectedRows = stmt.executeUpdate();
            return affectedRows > 0;
            
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Error updating last login for user ID: " + userId, e);
        }
        
        return false;
    }
    
    /**
     * Extract User object from ResultSet.
     * @param rs ResultSet
     * @return User object
     * @throws SQLException if error reading result set
     */
    private User extractUserFromResultSet(ResultSet rs) throws SQLException {
        User user = new User();
        user.setId(rs.getInt("id"));
        user.setUsername(rs.getString("username"));
        user.setPasswordHash(rs.getString("password_hash"));
        user.setSalt(rs.getString("salt"));
        
        Timestamp createdAt = rs.getTimestamp("created_at");
        if (createdAt != null) {
            user.setCreatedAt(createdAt.toLocalDateTime());
        }
        
        Timestamp lastLogin = rs.getTimestamp("last_login");
        if (lastLogin != null) {
            user.setLastLogin(lastLogin.toLocalDateTime());
        }
        
        user.setFailedLoginAttempts(rs.getInt("failed_login_attempts"));
        
        Timestamp lockedUntil = rs.getTimestamp("account_locked_until");
        if (lockedUntil != null) {
            user.setAccountLockedUntil(lockedUntil.toLocalDateTime());
        }
        
        user.setThemePreference(rs.getString("theme_preference"));
        
        return user;
    }
}
