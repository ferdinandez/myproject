@echo off
echo ========================================
echo CONVERT WITH DEBUG MODE
echo ========================================
echo.

set PANDOC="C:\Program Files\Pandoc\pandoc.exe"
set PATH=%PATH%;C:\Program Files\MiKTeX\miktex\bin\x64
set PATH=%PATH%;%LOCALAPPDATA%\Programs\MiKTeX\miktex\bin\x64

echo [1] Checking Pandoc...
if exist %PANDOC% (
    echo     [OK] Pandoc found
) else (
    echo     [ERROR] Pandoc not found
    pause
    exit /b 1
)

echo.
echo [2] Testing LaTeX engine...
where xelatex >nul 2>nul
if %ERRORLEVEL% EQU 0 (
    echo     [OK] XeLaTeX found
) else (
    echo     [WARNING] XeLaTeX not found in PATH
    echo     Trying to add MiKTeX to PATH...
)

echo.
echo [3] Starting conversion (with verbose output)...
echo     This will show detailed progress
echo.

REM Convert dengan verbose dan error output
%PANDOC% BUKU_TUTORIAL_COMPLETE.md ^
  -o Buku_Tutorial_SmartExpenseTracker.pdf ^
  --pdf-engine=xelatex ^
  --toc ^
  --toc-depth=3 ^
  -V geometry:margin=1in ^
  -V fontsize=11pt ^
  -V documentclass=report ^
  -V lang=id ^
  -V papersize=a4 ^
  --verbose 2>&1

echo.
echo ========================================
if %ERRORLEVEL% EQU 0 (
    echo [SUCCESS] Conversion completed!
    echo.
    if exist "Buku_Tutorial_SmartExpenseTracker.pdf" (
        echo PDF file created successfully
        start Buku_Tutorial_SmartExpenseTracker.pdf
    ) else (
        echo ERROR: PDF file not found
    )
) else (
    echo [ERROR] Conversion failed with error code: %ERRORLEVEL%
    echo.
    echo Check the error messages above
)
echo ========================================

pause
