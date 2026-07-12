-- Create database untuk Smart Expense Tracker
-- Run this in phpMyAdmin or MySQL command line

CREATE DATABASE IF NOT EXISTS smart_expense_tracker 
    DEFAULT CHARACTER SET utf8mb4 
    DEFAULT COLLATE utf8mb4_unicode_ci;

-- Switch to the database
USE smart_expense_tracker;

-- Message
SELECT 'Database smart_expense_tracker created successfully!' AS message;
