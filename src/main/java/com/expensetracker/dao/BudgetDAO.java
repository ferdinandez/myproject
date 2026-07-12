package com.expensetracker.dao;

import com.expensetracker.model.Budget;
import com.expensetracker.util.DatabaseManager;

import java.sql.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * Data Access Object for Budget entity.
 */
public class BudgetDAO {
    private static final Logger LOGGER = Logger.getLogger(BudgetDAO.class.getName());
    
    /**
     * Insert new budget.
     * @param budget Budget object
     * @return generated budget ID, or -1 if failed
     */
    public int insert(Budget budget) {
        String sql = "INSERT INTO budgets (user_id, category, limit_amount, period_start, " +
                    "period_end, created_at) VALUES (?, ?, ?, ?, ?, ?)";
        
        try (Connection conn = DatabaseManager.getInstance().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            
            stmt.setInt(1, budget.getUserId());
            stmt.setString(2, budget.getCategory());
            stmt.setDouble(3, budget.getLimitAmount());
            stmt.setDate(4, Date.valueOf(budget.getPeriodStart()));
            stmt.setDate(5, Date.valueOf(budget.getPeriodEnd()));
            stmt.setTimestamp(6, Timestamp.valueOf(LocalDateTime.now()));
            
            int affectedRows = stmt.executeUpdate();
            
            if (affectedRows > 0) {
                ResultSet generatedKeys = stmt.getGeneratedKeys();
                if (generatedKeys.next()) {
                    int budgetId = generatedKeys.getInt(1);
                    budget.setId(budgetId);
                    LOGGER.info("Budget inserted with ID: " + budgetId);
                    return budgetId;
                }
            }
            
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Error inserting budget", e);
        }
        
        return -1;
    }
    
    /**
     * Update existing budget.
     * @param budget Budget object
     * @return true if update successful
     */
    public boolean update(Budget budget) {
        String sql = "UPDATE budgets SET category = ?, limit_amount = ?, " +
                    "period_start = ?, period_end = ? WHERE id = ?";
        
        try (Connection conn = DatabaseManager.getInstance().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, budget.getCategory());
            stmt.setDouble(2, budget.getLimitAmount());
            stmt.setDate(3, Date.valueOf(budget.getPeriodStart()));
            stmt.setDate(4, Date.valueOf(budget.getPeriodEnd()));
            stmt.setInt(5, budget.getId());
            
            int affectedRows = stmt.executeUpdate();
            
            if (affectedRows > 0) {
                LOGGER.info("Budget updated: " + budget.getId());
                return true;
            }
            
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Error updating budget: " + budget.getId(), e);
        }
        
        return false;
    }
    
    /**
     * Delete budget by ID.
     * @param id budget ID
     * @return true if delete successful
     */
    public boolean delete(int id) {
        String sql = "DELETE FROM budgets WHERE id = ?";
        
        try (Connection conn = DatabaseManager.getInstance().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, id);
            int affectedRows = stmt.executeUpdate();
            
            if (affectedRows > 0) {
                LOGGER.info("Budget deleted: " + id);
                return true;
            }
            
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Error deleting budget: " + id, e);
        }
        
        return false;
    }
    
    /**
     * Find budget by ID.
     * @param id budget ID
     * @return Budget object or null if not found
     */
    public Budget findById(int id) {
        String sql = "SELECT * FROM budgets WHERE id = ?";
        
        try (Connection conn = DatabaseManager.getInstance().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();
            
            if (rs.next()) {
                return extractBudgetFromResultSet(rs);
            }
            
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Error finding budget by ID: " + id, e);
        }
        
        return null;
    }
    
    /**
     * Find all budgets for a user.
     * @param userId user ID
     * @return List of budgets
     */
    public List<Budget> findByUserId(int userId) {
        String sql = "SELECT * FROM budgets WHERE user_id = ? ORDER BY created_at DESC";
        List<Budget> budgets = new ArrayList<>();
        
        try (Connection conn = DatabaseManager.getInstance().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, userId);
            ResultSet rs = stmt.executeQuery();
            
            while (rs.next()) {
                budgets.add(extractBudgetFromResultSet(rs));
            }
            
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Error finding budgets for user: " + userId, e);
        }
        
        return budgets;
    }
    
    /**
     * Find active budgets for a user (current date within period).
     * @param userId user ID
     * @return List of active budgets
     */
    public List<Budget> findActiveBudgets(int userId) {
        String sql = "SELECT * FROM budgets WHERE user_id = ? AND ? BETWEEN period_start AND period_end";
        List<Budget> budgets = new ArrayList<>();
        
        try (Connection conn = DatabaseManager.getInstance().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, userId);
            stmt.setDate(2, Date.valueOf(LocalDate.now()));
            
            ResultSet rs = stmt.executeQuery();
            
            while (rs.next()) {
                budgets.add(extractBudgetFromResultSet(rs));
            }
            
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Error finding active budgets", e);
        }
        
        return budgets;
    }
    
    /**
     * Find budget by category and period.
     * @param userId user ID
     * @param category category name
     * @param date date to check
     * @return Budget object or null if not found
     */
    public Budget findByCategoryAndDate(int userId, String category, LocalDate date) {
        String sql = "SELECT * FROM budgets WHERE user_id = ? AND category = ? " +
                    "AND ? BETWEEN period_start AND period_end LIMIT 1";
        
        try (Connection conn = DatabaseManager.getInstance().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, userId);
            stmt.setString(2, category);
            stmt.setDate(3, Date.valueOf(date));
            
            ResultSet rs = stmt.executeQuery();
            
            if (rs.next()) {
                return extractBudgetFromResultSet(rs);
            }
            
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Error finding budget by category and date", e);
        }
        
        return null;
    }
    
    /**
     * Extract Budget object from ResultSet.
     * @param rs ResultSet
     * @return Budget object
     * @throws SQLException if error reading result set
     */
    private Budget extractBudgetFromResultSet(ResultSet rs) throws SQLException {
        Budget budget = new Budget();
        budget.setId(rs.getInt("id"));
        budget.setUserId(rs.getInt("user_id"));
        budget.setCategory(rs.getString("category"));
        budget.setLimitAmount(rs.getDouble("limit_amount"));
        
        Date periodStart = rs.getDate("period_start");
        if (periodStart != null) {
            budget.setPeriodStart(periodStart.toLocalDate());
        }
        
        Date periodEnd = rs.getDate("period_end");
        if (periodEnd != null) {
            budget.setPeriodEnd(periodEnd.toLocalDate());
        }
        
        Timestamp createdAt = rs.getTimestamp("created_at");
        if (createdAt != null) {
            budget.setCreatedAt(createdAt.toLocalDateTime());
        }
        
        return budget;
    }
}
