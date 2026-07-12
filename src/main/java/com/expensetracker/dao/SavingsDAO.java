package com.expensetracker.dao;

import com.expensetracker.model.SavingsTarget;
import com.expensetracker.util.DatabaseManager;

import java.sql.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * Data Access Object for SavingsTarget entity.
 */
public class SavingsDAO {
    private static final Logger LOGGER = Logger.getLogger(SavingsDAO.class.getName());
    
    /**
     * Insert new savings target.
     * @param target SavingsTarget object
     * @return generated target ID, or -1 if failed
     */
    public int insert(SavingsTarget target) {
        String sql = "INSERT INTO savings_targets (user_id, name, target_amount, current_amount, " +
                    "deadline, created_at) VALUES (?, ?, ?, ?, ?, ?)";
        
        try (Connection conn = DatabaseManager.getInstance().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            
            stmt.setInt(1, target.getUserId());
            stmt.setString(2, target.getName());
            stmt.setDouble(3, target.getTargetAmount());
            stmt.setDouble(4, target.getCurrentAmount());
            stmt.setDate(5, Date.valueOf(target.getDeadline()));
            stmt.setTimestamp(6, Timestamp.valueOf(LocalDateTime.now()));
            
            int affectedRows = stmt.executeUpdate();
            
            if (affectedRows > 0) {
                ResultSet generatedKeys = stmt.getGeneratedKeys();
                if (generatedKeys.next()) {
                    int targetId = generatedKeys.getInt(1);
                    target.setId(targetId);
                    LOGGER.info("Savings target inserted with ID: " + targetId);
                    return targetId;
                }
            }
            
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Error inserting savings target", e);
        }
        
        return -1;
    }
    
    /**
     * Update existing savings target.
     * @param target SavingsTarget object
     * @return true if update successful
     */
    public boolean update(SavingsTarget target) {
        String sql = "UPDATE savings_targets SET name = ?, target_amount = ?, " +
                    "current_amount = ?, deadline = ? WHERE id = ?";
        
        try (Connection conn = DatabaseManager.getInstance().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, target.getName());
            stmt.setDouble(2, target.getTargetAmount());
            stmt.setDouble(3, target.getCurrentAmount());
            stmt.setDate(4, Date.valueOf(target.getDeadline()));
            stmt.setInt(5, target.getId());
            
            int affectedRows = stmt.executeUpdate();
            
            if (affectedRows > 0) {
                LOGGER.info("Savings target updated: " + target.getId());
                return true;
            }
            
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Error updating savings target: " + target.getId(), e);
        }
        
        return false;
    }
    
    /**
     * Delete savings target by ID.
     * @param id target ID
     * @return true if delete successful
     */
    public boolean delete(int id) {
        String sql = "DELETE FROM savings_targets WHERE id = ?";
        
        try (Connection conn = DatabaseManager.getInstance().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, id);
            int affectedRows = stmt.executeUpdate();
            
            if (affectedRows > 0) {
                LOGGER.info("Savings target deleted: " + id);
                return true;
            }
            
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Error deleting savings target: " + id, e);
        }
        
        return false;
    }
    
    /**
     * Find savings target by ID.
     * @param id target ID
     * @return SavingsTarget object or null if not found
     */
    public SavingsTarget findById(int id) {
        String sql = "SELECT * FROM savings_targets WHERE id = ?";
        
        try (Connection conn = DatabaseManager.getInstance().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();
            
            if (rs.next()) {
                return extractSavingsTargetFromResultSet(rs);
            }
            
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Error finding savings target by ID: " + id, e);
        }
        
        return null;
    }
    
    /**
     * Find all savings targets for a user.
     * @param userId user ID
     * @return List of savings targets
     */
    public List<SavingsTarget> findByUserId(int userId) {
        String sql = "SELECT * FROM savings_targets WHERE user_id = ? ORDER BY deadline ASC";
        List<SavingsTarget> targets = new ArrayList<>();
        
        try (Connection conn = DatabaseManager.getInstance().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, userId);
            ResultSet rs = stmt.executeQuery();
            
            while (rs.next()) {
                targets.add(extractSavingsTargetFromResultSet(rs));
            }
            
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Error finding savings targets for user: " + userId, e);
        }
        
        return targets;
    }
    
    /**
     * Find active savings targets (not yet achieved and not expired).
     * @param userId user ID
     * @return List of active targets
     */
    public List<SavingsTarget> findActiveTargets(int userId) {
        String sql = "SELECT * FROM savings_targets WHERE user_id = ? " +
                    "AND current_amount < target_amount AND deadline >= ? " +
                    "ORDER BY deadline ASC";
        List<SavingsTarget> targets = new ArrayList<>();
        
        try (Connection conn = DatabaseManager.getInstance().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, userId);
            stmt.setDate(2, Date.valueOf(LocalDate.now()));
            
            ResultSet rs = stmt.executeQuery();
            
            while (rs.next()) {
                targets.add(extractSavingsTargetFromResultSet(rs));
            }
            
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Error finding active savings targets", e);
        }
        
        return targets;
    }
    
    /**
     * Update current amount for savings target.
     * @param id target ID
     * @param amount new current amount
     * @return true if update successful
     */
    public boolean updateCurrentAmount(int id, double amount) {
        String sql = "UPDATE savings_targets SET current_amount = ? WHERE id = ?";
        
        try (Connection conn = DatabaseManager.getInstance().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setDouble(1, amount);
            stmt.setInt(2, id);
            
            int affectedRows = stmt.executeUpdate();
            
            if (affectedRows > 0) {
                LOGGER.info("Updated current amount for savings target: " + id);
                return true;
            }
            
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Error updating current amount", e);
        }
        
        return false;
    }
    
    /**
     * Extract SavingsTarget object from ResultSet.
     * @param rs ResultSet
     * @return SavingsTarget object
     * @throws SQLException if error reading result set
     */
    private SavingsTarget extractSavingsTargetFromResultSet(ResultSet rs) throws SQLException {
        SavingsTarget target = new SavingsTarget();
        target.setId(rs.getInt("id"));
        target.setUserId(rs.getInt("user_id"));
        target.setName(rs.getString("name"));
        target.setTargetAmount(rs.getDouble("target_amount"));
        target.setCurrentAmount(rs.getDouble("current_amount"));
        
        Date deadline = rs.getDate("deadline");
        if (deadline != null) {
            target.setDeadline(deadline.toLocalDate());
        }
        
        Timestamp createdAt = rs.getTimestamp("created_at");
        if (createdAt != null) {
            target.setCreatedAt(createdAt.toLocalDateTime());
        }
        
        return target;
    }
}
