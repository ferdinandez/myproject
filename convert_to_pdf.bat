@echo off
REM Script untuk convert Markdown ke PDF
REM Ganti path pandoc sesuai lokasi instalasi Anda

echo ========================================
echo CONVERT MARKDOWN TO PDF
echo ========================================
echo.

REM Cek apakah pandoc ada di PATH
where pandoc >nul 2>nul
if %ERRORLEVEL% EQU 0 (
    echo [OK] Pandoc ditemukan di PATH
    set PANDOC_CMD=pandoc
) else (
    echo [WARNING] Pandoc tidak ditemukan di PATH
    echo Coba gunakan path manual...
    
    REM Coba path default instalasi
    if exist "C:\Program Files\Pandoc\pandoc.exe" (
        set PANDOC_CMD="C:\Program Files\Pandoc\pandoc.exe"
        echo [OK] Pandoc ditemukan di: C:\Program Files\Pandoc\
    ) else if exist "%LOCALAPPDATA%\Pandoc\pandoc.exe" (
        set PANDOC_CMD="%LOCALAPPDATA%\Pandoc\pandoc.exe"
        echo [OK] Pandoc ditemukan di: %LOCALAPPDATA%\Pandoc\
    ) else if exist "C:\Pandoc\pandoc.exe" (
        set PANDOC_CMD="C:\Pandoc\pandoc.exe"
        echo [OK] Pandoc ditemukan di: C:\Pandoc\
    ) else (
        echo [ERROR] Pandoc tidak ditemukan!
        echo.
        echo Silakan:
        echo 1. Download Pandoc dari: https://pandoc.org/installing.html
        echo 2. Extract ke folder (misal C:\Pandoc)
        echo 3. Atau install dengan installer
        echo.
        pause
        exit /b 1
    )
)

echo.
echo Starting conversion...
echo Input : BUKU_TUTORIAL_COMPLETE.md
echo Output: Buku_Tutorial_SmartExpenseTracker.pdf
echo.

REM Set PATH to include MiKTeX
set PATH=%PATH%;C:\Program Files\MiKTeX\miktex\bin\x64
set PATH=%PATH%;%LOCALAPPDATA%\Programs\MiKTeX\miktex\bin\x64

REM Convert dengan options yang optimal
%PANDOC_CMD% BUKU_TUTORIAL_COMPLETE.md ^
  -o Buku_Tutorial_SmartExpenseTracker.pdf ^
  --pdf-engine=xelatex ^
  --toc ^
  --toc-depth=3 ^
  -V geometry:margin=1in ^
  -V fontsize=11pt ^
  -V documentclass=report ^
  -V lang=id ^
  -V papersize=a4

if %ERRORLEVEL% EQU 0 (
    echo.
    echo ========================================
    echo [SUCCESS] PDF berhasil dibuat!
    echo ========================================
    echo.
    echo File: Buku_Tutorial_SmartExpenseTracker.pdf
    echo.
    echo Membuka PDF...
    start Buku_Tutorial_SmartExpenseTracker.pdf
) else (
    echo.
    echo ========================================
    echo [ERROR] Conversion gagal!
    echo ========================================
    echo.
    echo Kemungkinan masalah:
    echo 1. LaTeX belum terinstall (butuh MiKTeX atau TinyTeX)
    echo 2. Pandoc version terlalu lama
    echo 3. Ada error di file Markdown
    echo.
    echo Coba install MiKTeX dari: https://miktex.org/download
    echo.
)

pause
