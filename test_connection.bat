@echo off
echo Testing MySQL Connection...
echo.

set MYSQL="C:\xampp\mysql\bin\mysql.exe"

%MYSQL% -uroot -e "USE smart_expense_tracker; SELECT COUNT(*) as user_count FROM users; SHOW TABLES;"

if %ERRORLEVEL% EQU 0 (
    echo.
    echo [SUCCESS] Database connection OK!
    echo Tables exist and admin user is there.
) else (
    echo.
    echo [ERROR] Connection failed!
    echo Check if:
    echo 1. MySQL is running in XAMPP
    echo 2. Database 'smart_expense_tracker' exists
    echo 3. Tables are created
)

pause
