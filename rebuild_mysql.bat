@echo off
echo ========================================
echo REBUILD FOR MYSQL
echo ========================================
echo.

echo [1] Cleaning old build...
call mvn clean

echo.
echo [2] Compiling with MySQL support...
call mvn compile

echo.
echo [3] Packaging JAR with dependencies...
call mvn package -DskipTests

if %ERRORLEVEL% EQU 0 (
    echo.
    echo ========================================
    echo [SUCCESS] Build complete!
    echo ========================================
    echo.
    echo JAR file: target\smart-expense-tracker-1.0.0-jar-with-dependencies.jar
    echo.
    echo You can now run: run_clean.bat
    echo.
) else (
    echo.
    echo [ERROR] Build failed!
    echo.
)

pause
