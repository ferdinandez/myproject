package com.expensetracker.dao;

import com.expensetracker.model.Transaction;
import com.expensetracker.model.TransactionType;
import com.expensetracker.util.DatabaseManager;

import java.sql.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * Data Access Object for Transaction entity.
 */
public class TransactionDAO {
    private static final Logger LOGGER = Logger.getLogger(TransactionDAO.class.getName());
    
    /**
     * Insert new transaction.
     * @param transaction Transaction object
     * @return generated transaction ID, or -1 if failed
     */
    public int insert(Transaction transaction) {
        String sql = "INSERT INTO transactions (user_id, title, type, category, amount, " +
                    "description, date, created_at, updated_at) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
        
        try (Connection conn = DatabaseManager.getInstance().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            
            stmt.setInt(1, transaction.getUserId());
            stmt.setString(2, transaction.getTitle());
            stmt.setString(3, transaction.getType().getValue());
            stmt.setString(4, transaction.getCategory());
            stmt.setDouble(5, transaction.getAmount());
            stmt.setString(6, transaction.getDescription());
            stmt.setDate(7, Date.valueOf(transaction.getDate()));
            stmt.setTimestamp(8, Timestamp.valueOf(LocalDateTime.now()));
            stmt.setTimestamp(9, Timestamp.valueOf(LocalDateTime.now()));
            
            int affectedRows = stmt.executeUpdate();
            
            if (affectedRows > 0) {
                ResultSet generatedKeys = stmt.getGeneratedKeys();
                if (generatedKeys.next()) {
                    int transactionId = generatedKeys.getInt(1);
                    transaction.setId(transactionId);
                    LOGGER.info("Transaction inserted with ID: " + transactionId);
                    return transactionId;
                }
            }
            
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Error inserting transaction", e);
        }
        
        return -1;
    }
    
    /**
     * Update existing transaction.
     * @param transaction Transaction object with updated data
     * @return true if update successful
     */
    public boolean update(Transaction transaction) {
        String sql = "UPDATE transactions SET title = ?, type = ?, category = ?, amount = ?, " +
                    "description = ?, date = ?, updated_at = ? WHERE id = ?";
        
        try (Connection conn = DatabaseManager.getInstance().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, transaction.getTitle());
            stmt.setString(2, transaction.getType().getValue());
            stmt.setString(3, transaction.getCategory());
            stmt.setDouble(4, transaction.getAmount());
            stmt.setString(5, transaction.getDescription());
            stmt.setDate(6, Date.valueOf(transaction.getDate()));
            stmt.setTimestamp(7, Timestamp.valueOf(LocalDateTime.now()));
            stmt.setInt(8, transaction.getId());
            
            int affectedRows = stmt.executeUpdate();
            
            if (affectedRows > 0) {
                LOGGER.info("Transaction updated: " + transaction.getId());
                return true;
            }
            
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Error updating transaction: " + transaction.getId(), e);
        }
        
        return false;
    }
    
    /**
     * Delete transaction by ID.
     * @param id transaction ID
     * @return true if delete successful
     */
    public boolean delete(int id) {
        String sql = "DELETE FROM transactions WHERE id = ?";
        
        try (Connection conn = DatabaseManager.getInstance().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, id);
            int affectedRows = stmt.executeUpdate();
            
            if (affectedRows > 0) {
                LOGGER.info("Transaction deleted: " + id);
                return true;
            }
            
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Error deleting transaction: " + id, e);
        }
        
        return false;
    }
    
    /**
     * Find transaction by ID.
     * @param id transaction ID
     * @return Transaction object or null if not found
     */
    public Transaction findById(int id) {
        String sql = "SELECT * FROM transactions WHERE id = ?";
        
        try (Connection conn = DatabaseManager.getInstance().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();
            
            if (rs.next()) {
                return extractTransactionFromResultSet(rs);
            }
            
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Error finding transaction by ID: " + id, e);
        }
        
        return null;
    }
    
    /**
     * Find all transactions for a user.
     * @param userId user ID
     * @return List of transactions, ordered by date descending
     */
    public List<Transaction> findByUserId(int userId) {
        String sql = "SELECT * FROM transactions WHERE user_id = ? ORDER BY date DESC, id DESC";
        List<Transaction> transactions = new ArrayList<>();
        
        try (Connection conn = DatabaseManager.getInstance().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, userId);
            ResultSet rs = stmt.executeQuery();
            
            while (rs.next()) {
                transactions.add(extractTransactionFromResultSet(rs));
            }
            
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Error finding transactions for user: " + userId, e);
        }
        
        return transactions;
    }
    
    /**
     * Find transactions by user and date range.
     * @param userId user ID
     * @param startDate start date (inclusive)
     * @param endDate end date (inclusive)
     * @return List of transactions
     */
    public List<Transaction> findByUserIdAndDateRange(int userId, LocalDate startDate, LocalDate endDate) {
        String sql = "SELECT * FROM transactions WHERE user_id = ? AND date BETWEEN ? AND ? " +
                    "ORDER BY date DESC, id DESC";
        List<Transaction> transactions = new ArrayList<>();
        
        try (Connection conn = DatabaseManager.getInstance().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, userId);
            stmt.setDate(2, Date.valueOf(startDate));
            stmt.setDate(3, Date.valueOf(endDate));
            
            ResultSet rs = stmt.executeQuery();
            
            while (rs.next()) {
                transactions.add(extractTransactionFromResultSet(rs));
            }
            
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Error finding transactions by date range", e);
        }
        
        return transactions;
    }
    
    /**
     * Find transactions by user and type.
     * @param userId user ID
     * @param type transaction type
     * @return List of transactions
     */
    public List<Transaction> findByUserIdAndType(int userId, TransactionType type) {
        String sql = "SELECT * FROM transactions WHERE user_id = ? AND type = ? " +
                    "ORDER BY date DESC, id DESC";
        List<Transaction> transactions = new ArrayList<>();
        
        try (Connection conn = DatabaseManager.getInstance().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, userId);
            stmt.setString(2, type.getValue());
            
            ResultSet rs = stmt.executeQuery();
            
            while (rs.next()) {
                transactions.add(extractTransactionFromResultSet(rs));
            }
            
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Error finding transactions by type", e);
        }
        
        return transactions;
    }
    
    /**
     * Get total amount by type for a user.
     * @param userId user ID
     * @param type transaction type
     * @return total amount
     */
    public double getTotalByType(int userId, TransactionType type) {
        String sql = "SELECT COALESCE(SUM(amount), 0) as total FROM transactions " +
                    "WHERE user_id = ? AND type = ?";
        
        try (Connection conn = DatabaseManager.getInstance().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, userId);
            stmt.setString(2, type.getValue());
            
            ResultSet rs = stmt.executeQuery();
            
            if (rs.next()) {
                return rs.getDouble("total");
            }
            
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Error calculating total by type", e);
        }
        
        return 0.0;
    }
    
    /**
     * Get transaction count for a user.
     * @param userId user ID
     * @return transaction count
     */
    public int getTransactionCount(int userId) {
        String sql = "SELECT COUNT(*) as count FROM transactions WHERE user_id = ?";
        
        try (Connection conn = DatabaseManager.getInstance().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, userId);
            ResultSet rs = stmt.executeQuery();
            
            if (rs.next()) {
                return rs.getInt("count");
            }
            
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Error getting transaction count", e);
        }
        
        return 0;
    }
    
    /**
     * Extract Transaction object from ResultSet.
     * @param rs ResultSet
     * @return Transaction object
     * @throws SQLException if error reading result set
     */
    private Transaction extractTransactionFromResultSet(ResultSet rs) throws SQLException {
        Transaction transaction = new Transaction();
        transaction.setId(rs.getInt("id"));
        transaction.setUserId(rs.getInt("user_id"));
        transaction.setTitle(rs.getString("title"));
        transaction.setType(TransactionType.fromString(rs.getString("type")));
        transaction.setCategory(rs.getString("category"));
        transaction.setAmount(rs.getDouble("amount"));
        transaction.setDescription(rs.getString("description"));
        
        Date date = rs.getDate("date");
        if (date != null) {
            transaction.setDate(date.toLocalDate());
        }
        
        Timestamp createdAt = rs.getTimestamp("created_at");
        if (createdAt != null) {
            transaction.setCreatedAt(createdAt.toLocalDateTime());
        }
        
        Timestamp updatedAt = rs.getTimestamp("updated_at");
        if (updatedAt != null) {
            transaction.setUpdatedAt(updatedAt.toLocalDateTime());
        }
        
        return transaction;
    }
}
