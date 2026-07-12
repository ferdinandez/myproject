-- Smart Expense Tracker Database Schema
-- Version: 1.0.0

-- Table: users
-- Stores user account information with authentication details
CREATE TABLE IF NOT EXISTS users (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    username TEXT NOT NULL UNIQUE,
    password_hash TEXT NOT NULL,
    salt TEXT NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    last_login TIMESTAMP,
    failed_login_attempts INTEGER DEFAULT 0,
    account_locked_until TIMESTAMP,
    theme_preference TEXT DEFAULT 'light',
    CHECK (theme_preference IN ('light', 'dark'))
);

-- Table: transactions
-- Stores all income and expense records
CREATE TABLE IF NOT EXISTS transactions (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    user_id INTEGER NOT NULL,
    title TEXT NOT NULL,
    type TEXT NOT NULL CHECK(type IN ('income', 'expense')),
    category TEXT NOT NULL,
    amount REAL NOT NULL CHECK(amount > 0 AND amount <= 999999999.99),
    description TEXT,
    date DATE NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE
);

-- Table: budgets
-- Stores budget limits per category for users
CREATE TABLE IF NOT EXISTS budgets (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    user_id INTEGER NOT NULL,
    category TEXT NOT NULL,
    limit_amount REAL NOT NULL CHECK(limit_amount > 0 AND limit_amount <= 999999999.99),
    period_start DATE NOT NULL,
    period_end DATE NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE,
    CHECK (period_end > period_start)
);

-- Table: savings_targets
-- Stores savings goals with progress tracking
CREATE TABLE IF NOT EXISTS savings_targets (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    user_id INTEGER NOT NULL,
    name TEXT NOT NULL,
    target_amount REAL NOT NULL CHECK(target_amount > 0 AND target_amount <= 999999999.99),
    current_amount REAL DEFAULT 0 CHECK(current_amount >= 0),
    deadline DATE NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE
);

-- Indexes for performance optimization
CREATE INDEX IF NOT EXISTS idx_transactions_user_date ON transactions(user_id, date DESC);
CREATE INDEX IF NOT EXISTS idx_transactions_category ON transactions(category);
CREATE INDEX IF NOT EXISTS idx_transactions_type ON transactions(type);
CREATE INDEX IF NOT EXISTS idx_transactions_user_type ON transactions(user_id, type);
CREATE INDEX IF NOT EXISTS idx_budgets_user_category ON budgets(user_id, category);
CREATE INDEX IF NOT EXISTS idx_savings_user ON savings_targets(user_id);

-- Insert default admin user
-- Username: admin
-- Password: admin123
-- Hash computed as SHA-256(admin123 + admin_salt_2024)
INSERT OR IGNORE INTO users (id, username, password_hash, salt, theme_preference)
VALUES (
    1,
    'admin',
    'dbe87f0b5d7876989cc5e15872457c98528348739b922bf93713763e47e430e4',
    'admin_salt_2024',
    'light'
);

-- Sample categories can be inferred from transactions
-- Income categories: Salary, Freelance, Investment, Gift, Other
-- Expense categories: Food, Transport, Entertainment, Bills, Shopping, Health, Education, Other
