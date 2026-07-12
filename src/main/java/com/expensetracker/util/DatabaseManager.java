package com.expensetracker.util;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Properties;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * Singleton class for managing MySQL database connection.
 * Handles database initialization, connection pooling, and resource management.
 */
public class DatabaseManager {
    private static final Logger LOGGER = Logger.getLogger(DatabaseManager.class.getName());
    private static DatabaseManager instance;
    private Connection connection;
    private Properties dbProperties;
    
    private DatabaseManager() {
        try {
            // Load database properties
            dbProperties = new Properties();
            InputStream is = getClass().getClassLoader()
                    .getResourceAsStream("database/db.properties");
            
            if (is == null) {
                throw new RuntimeException("db.properties not found");
            }
            
            dbProperties.load(is);
            LOGGER.info("Database properties loaded");
            
            // Load MySQL JDBC driver
            Class.forName("com.mysql.cj.jdbc.Driver");
            LOGGER.info("MySQL JDBC Driver loaded");
            
        } catch (Exception e) {
            LOGGER.log(Level.SEVERE, "Failed to initialize DatabaseManager", e);
            throw new RuntimeException("Database initialization failed", e);
        }
    }
    
    /**
     * Get singleton instance of DatabaseManager.
     * @return DatabaseManager instance
     */
    public static synchronized DatabaseManager getInstance() {
        if (instance == null) {
            instance = new DatabaseManager();
        }
        return instance;
    }
    
    /**
     * Get database connection. Creates new connection if not exists.
     * @return SQL Connection
     * @throws SQLException if connection fails
     */
    public Connection getConnection() throws SQLException {
        if (connection == null || connection.isClosed()) {
            String host = dbProperties.getProperty("db.host", "localhost");
            String port = dbProperties.getProperty("db.port", "3306");
            String dbName = dbProperties.getProperty("db.name", "smart_expense_tracker");
            String username = dbProperties.getProperty("db.username", "root");
            String password = dbProperties.getProperty("db.password", "");
            
            String url = String.format(
                "jdbc:mysql://%s:%s/%s?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true",
                host, port, dbName
            );
            
            connection = DriverManager.getConnection(url, username, password);
            connection.setAutoCommit(true);
            
            LOGGER.info("MySQL connection established to: " + host + ":" + port + "/" + dbName);
        }
        return connection;
    }
    
    /**
     * Initialize database by creating tables and indexes.
     * Reads schema from SQL file and executes it.
     * For MySQL: Use schema_mysql.sql or run it manually in phpMyAdmin
     */
    public void initializeDatabase() {
        try (Connection conn = getConnection();
             Statement stmt = conn.createStatement()) {
            
            // Try to read MySQL schema
            InputStream is = getClass().getClassLoader()
                    .getResourceAsStream("database/schema_mysql.sql");
            
            if (is == null) {
                LOGGER.warning("schema_mysql.sql not found. Please run it manually in phpMyAdmin");
                return;
            }
            
            BufferedReader reader = new BufferedReader(new InputStreamReader(is));
            StringBuilder sql = new StringBuilder();
            String line;
            
            while ((line = reader.readLine()) != null) {
                // Skip comments and empty lines
                line = line.trim();
                if (line.isEmpty() || line.startsWith("--") || line.startsWith("USE ")) {
                    continue;
                }
                sql.append(line).append(" ");
            }
            
            // Execute SQL statements
            String[] statements = sql.toString().split(";");
            for (String statement : statements) {
                statement = statement.trim();
                if (!statement.isEmpty()) {
                    try {
                        stmt.execute(statement);
                    } catch (SQLException e) {
                        // Log but continue - table might already exist
                        LOGGER.log(Level.WARNING, "SQL execution warning: " + e.getMessage());
                    }
                }
            }
            
            LOGGER.info("Database schema initialized successfully");
            
        } catch (Exception e) {
            LOGGER.log(Level.SEVERE, "Failed to initialize database schema", e);
            // Don't throw - database might already be initialized
            LOGGER.warning("Please ensure database tables are created manually in phpMyAdmin");
        }
    }
    
    /**
     * Close database connection.
     */
    public void closeConnection() {
        try {
            if (connection != null && !connection.isClosed()) {
                connection.close();
                LOGGER.info("Database connection closed");
            }
        } catch (SQLException e) {
            LOGGER.log(Level.WARNING, "Error closing database connection", e);
        }
    }
    
    /**
     * Get database connection URL.
     * @return database connection info
     */
    public String getDatabaseInfo() {
        String host = dbProperties.getProperty("db.host", "localhost");
        String port = dbProperties.getProperty("db.port", "3306");
        String dbName = dbProperties.getProperty("db.name", "smart_expense_tracker");
        return String.format("MySQL @ %s:%s/%s", host, port, dbName);
    }
}
