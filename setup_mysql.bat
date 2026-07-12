@echo off
echo ========================================
echo SETUP MYSQL DATABASE
echo ========================================
echo.

echo This script will setup the MySQL database for Smart Expense Tracker
echo.
echo Prerequisites:
echo - XAMPP installed
echo - MySQL service running
echo.

set MYSQL_PATH="C:\xampp\mysql\bin\mysql.exe"
set MYSQL_USER=root
set MYSQL_PASS=

echo Checking MySQL installation...
if exist %MYSQL_PATH% (
    echo [OK] MySQL found
) else (
    echo [ERROR] MySQL not found at: %MYSQL_PATH%
    echo Please update MYSQL_PATH in this script
    pause
    exit /b 1
)

echo.
echo Creating database...
%MYSQL_PATH% -u%MYSQL_USER% -e "CREATE DATABASE IF NOT EXISTS smart_expense_tracker DEFAULT CHARACTER SET utf8mb4 DEFAULT COLLATE utf8mb4_unicode_ci;"

if %ERRORLEVEL% EQU 0 (
    echo [OK] Database created
) else (
    echo [ERROR] Failed to create database
    pause
    exit /b 1
)

echo.
echo Importing schema...
%MYSQL_PATH% -u%MYSQL_USER% smart_expense_tracker < src\main\resources\database\schema_mysql.sql

if %ERRORLEVEL% EQU 0 (
    echo [OK] Schema imported
) else (
    echo [ERROR] Failed to import schema
    pause
    exit /b 1
)

echo.
echo ========================================
echo [SUCCESS] MySQL database setup complete!
echo ========================================
echo.
echo Database: smart_expense_tracker
echo Tables: users, transactions, budgets, savings_targets
echo Default user: admin / admin123
echo.
echo You can now:
echo 1. Build the application: mvn clean package
echo 2. Run the application
echo 3. Open phpMyAdmin to view data: http://localhost/phpmyadmin
echo.

pause
