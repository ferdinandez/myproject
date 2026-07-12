@echo off
echo ========================================
echo CONVERT MARKDOWN TO PDF (WITH STYLING)
echo ========================================
echo.

set PANDOC="C:\Program Files\Pandoc\pandoc.exe"

if exist %PANDOC% (
    echo [OK] Pandoc found
) else (
    echo [ERROR] Pandoc not found
    pause
    exit /b 1
)

echo.
echo Converting with custom styling...
echo This will create a professionally formatted PDF
echo.

%PANDOC% BUKU_TUTORIAL_COMPLETE.md ^
  -o Buku_Tutorial_Professional.pdf ^
  --pdf-engine=xelatex ^
  --toc ^
  --toc-depth=3 ^
  --number-sections ^
  -V geometry:margin=2.5cm ^
  -V fontsize=11pt ^
  -V documentclass=report ^
  -V lang=id ^
  -V papersize=a4 ^
  -V colorlinks=true ^
  -V linkcolor=blue ^
  -V urlcolor=blue

if %ERRORLEVEL% EQU 0 (
    echo.
    echo [SUCCESS] PDF created!
    echo File: Buku_Tutorial_Professional.pdf
    echo.
    start Buku_Tutorial_Professional.pdf
) else (
    echo.
    echo [ERROR] Conversion failed
)

pause
