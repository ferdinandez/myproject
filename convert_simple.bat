@echo off
echo ========================================
echo CONVERT MARKDOWN TO PDF - SIMPLE VERSION
echo ========================================
echo.

REM Set lokasi Pandoc dan MiKTeX secara explicit
set PANDOC="C:\Program Files\Pandoc\pandoc.exe"
set PATH=%PATH%;C:\Program Files\MiKTeX\miktex\bin\x64
set PATH=%PATH%;%LOCALAPPDATA%\Programs\MiKTeX\miktex\bin\x64

echo Checking Pandoc...
if exist %PANDOC% (
    echo [OK] Pandoc found!
) else (
    echo [ERROR] Pandoc not found at: %PANDOC%
    pause
    exit /b 1
)

echo.
echo Starting conversion...
echo Input : BUKU_TUTORIAL_COMPLETE.md
echo Output: Buku_Tutorial_SmartExpenseTracker.pdf
echo.
echo Please wait... This may take 1-2 minutes on first run.
echo.

REM Run Pandoc
%PANDOC% BUKU_TUTORIAL_COMPLETE.md -o Buku_Tutorial_SmartExpenseTracker.pdf --pdf-engine=xelatex --toc --toc-depth=3 -V geometry:margin=1in -V fontsize=11pt -V documentclass=report -V lang=id -V papersize=a4

if %ERRORLEVEL% EQU 0 (
    echo.
    echo ========================================
    echo [SUCCESS] PDF created successfully!
    echo ========================================
    echo.
    echo Opening PDF...
    start Buku_Tutorial_SmartExpenseTracker.pdf
) else (
    echo.
    echo ========================================
    echo [ERROR] Conversion failed!
    echo ========================================
    echo.
    echo Check if MiKTeX is installed properly.
    echo.
)

pause
