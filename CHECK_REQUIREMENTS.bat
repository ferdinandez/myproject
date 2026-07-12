@echo off
echo ========================================
echo CHECK REQUIREMENTS FOR PDF CONVERSION
echo ========================================
echo.

echo [1] Checking Pandoc...
where pandoc >nul 2>nul
if %ERRORLEVEL% EQU 0 (
    echo     [OK] Pandoc is installed
    pandoc --version | findstr /C:"pandoc"
) else (
    echo     [X] Pandoc NOT installed
    echo     Download: https://github.com/jgm/pandoc/releases/latest
)

echo.
echo [2] Checking MiKTeX (LaTeX)...
where pdflatex >nul 2>nul
if %ERRORLEVEL% EQU 0 (
    echo     [OK] MiKTeX is installed
    pdflatex --version | findstr /C:"pdfTeX"
) else (
    echo     [X] MiKTeX NOT installed
    echo     Download: https://miktex.org/download
)

echo.
echo [3] Checking XeLaTeX...
where xelatex >nul 2>nul
if %ERRORLEVEL% EQU 0 (
    echo     [OK] XeLaTeX is available
) else (
    echo     [X] XeLaTeX NOT available (comes with MiKTeX)
)

echo.
echo ========================================
echo SUMMARY
echo ========================================

where pandoc >nul 2>nul
set PANDOC_OK=%ERRORLEVEL%

where pdflatex >nul 2>nul
set LATEX_OK=%ERRORLEVEL%

if %PANDOC_OK% EQU 0 (
    if %LATEX_OK% EQU 0 (
        echo [SUCCESS] All requirements met!
        echo.
        echo You can now convert Markdown to PDF.
        echo Run: convert_to_pdf.bat
    ) else (
        echo [WARNING] Pandoc OK, but MiKTeX missing
        echo.
        echo Please install MiKTeX:
        echo 1. Read: INSTALL_MIKTEX.md
        echo 2. Download: https://miktex.org/download
    )
) else (
    if %LATEX_OK% EQU 0 (
        echo [WARNING] MiKTeX OK, but Pandoc missing
        echo.
        echo Please install Pandoc:
        echo Download: https://github.com/jgm/pandoc/releases/latest
    ) else (
        echo [ERROR] Both Pandoc and MiKTeX missing
        echo.
        echo Please install:
        echo 1. Pandoc: https://github.com/jgm/pandoc/releases/latest
        echo 2. MiKTeX: https://miktex.org/download
        echo.
        echo Read: INSTALL_MIKTEX.md and CARA_CONVERT_PDF.md
    )
)

echo.
pause
