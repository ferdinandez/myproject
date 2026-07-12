@echo off
echo ========================================
echo SMART EXPENSE TRACKER - DEBUG MODE
echo ========================================
echo.

echo [1] Checking Java...
java -version
if %ERRORLEVEL% NEQ 0 (
    echo [ERROR] Java not found!
    pause
    exit /b 1
)

echo.
echo [2] Checking JAR file...
if exist "target\smart-expense-tracker-1.0.0-jar-with-dependencies.jar" (
    echo [OK] JAR file exists
) else (
    echo [ERROR] JAR file not found!
    pause
    exit /b 1
)

echo.
echo [3] Checking MySQL...
tasklist | find "mysqld.exe" >nul
if %ERRORLEVEL% EQU 0 (
    echo [OK] MySQL is running
) else (
    echo [WARNING] MySQL not detected
    echo Please start MySQL in XAMPP
)

echo.
echo [4] Starting application with logging...
echo.
echo Login credentials:
echo   Username: admin
echo   Password: admin123
echo.
echo Press Ctrl+C to stop if it hangs
echo.

java -jar target\smart-expense-tracker-1.0.0-jar-with-dependencies.jar 2>&1

echo.
echo Application closed.
pause
