@echo off
echo ========================================
echo FAST CONVERSION (No TOC, minimal options)
echo ========================================
echo.

set PANDOC="C:\Program Files\Pandoc\pandoc.exe"
set PATH=%PATH%;%LOCALAPPDATA%\Programs\MiKTeX\miktex\bin\x64

echo Converting with minimal options for speed...
echo.

REM Simple conversion - faster
%PANDOC% BUKU_TUTORIAL_COMPLETE.md -o Buku_Tutorial.pdf

if %ERRORLEVEL% EQU 0 (
    echo.
    echo [SUCCESS] PDF created!
    echo File: Buku_Tutorial.pdf
    start Buku_Tutorial.pdf
) else (
    echo [ERROR] Failed
)

pause
