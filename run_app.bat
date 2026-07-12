@echo off
echo ========================================
echo SMART EXPENSE TRACKER - MYSQL VERSION
echo ========================================
echo.

echo Starting application...
echo.
echo Login credentials:
echo Username: admin
echo Password: admin123
echo.

cd /d "%~dp0"
java -jar target\smart-expense-tracker-1.0.0-jar-with-dependencies.jar

if %ERRORLEVEL% NEQ 0 (
    echo.
    echo [ERROR] Application failed to start
    echo.
    echo Possible issues:
    echo 1. Java not installed or not in PATH
    echo 2. MySQL not running (start XAMPP)
    echo 3. Database not created
    echo 4. Wrong credentials in db.properties
    echo.
    pause
)
