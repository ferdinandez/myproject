@echo off
echo ========================================
echo CONVERT WITH ALTERNATIVE ENGINE (pdflatex)
echo ========================================
echo.

set PANDOC="C:\Program Files\Pandoc\pandoc.exe"
set PATH=%PATH%;C:\Program Files\MiKTeX\miktex\bin\x64
set PATH=%PATH%;%LOCALAPPDATA%\Programs\MiKTeX\miktex\bin\x64

echo Starting conversion with pdflatex engine...
echo (This might handle special characters better)
echo.

%PANDOC% BUKU_TUTORIAL_COMPLETE.md ^
  -o Buku_Tutorial_SmartExpenseTracker.pdf ^
  --pdf-engine=pdflatex ^
  --toc ^
  --toc-depth=3 ^
  -V geometry:margin=1in ^
  -V fontsize=11pt ^
  -V documentclass=report ^
  -V lang=id ^
  -V papersize=a4

if %ERRORLEVEL% EQU 0 (
    echo.
    echo [SUCCESS] PDF created!
    start Buku_Tutorial_SmartExpenseTracker.pdf
) else (
    echo.
    echo [ERROR] Failed. Error code: %ERRORLEVEL%
)

pause
