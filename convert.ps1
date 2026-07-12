# PowerShell script untuk convert Markdown ke PDF
Write-Host "========================================" -ForegroundColor Cyan
Write-Host "CONVERT MARKDOWN TO PDF" -ForegroundColor Cyan
Write-Host "========================================" -ForegroundColor Cyan
Write-Host ""

# Set lokasi Pandoc
$pandoc = "C:\Program Files\Pandoc\pandoc.exe"

# Add MiKTeX to PATH
$env:Path += ";C:\Program Files\MiKTeX\miktex\bin\x64"
$env:Path += ";$env:LOCALAPPDATA\Programs\MiKTeX\miktex\bin\x64"

# Check Pandoc
if (Test-Path $pandoc) {
    Write-Host "[OK] Pandoc found!" -ForegroundColor Green
} else {
    Write-Host "[ERROR] Pandoc not found at: $pandoc" -ForegroundColor Red
    Read-Host "Press Enter to exit"
    exit 1
}

Write-Host ""
Write-Host "Starting conversion..." -ForegroundColor Yellow
Write-Host "Input : BUKU_TUTORIAL_COMPLETE.md"
Write-Host "Output: Buku_Tutorial_SmartExpenseTracker.pdf"
Write-Host ""
Write-Host "Please wait... (1-2 minutes on first run)" -ForegroundColor Yellow
Write-Host ""

# Run Pandoc
& $pandoc BUKU_TUTORIAL_COMPLETE.md `
    -o Buku_Tutorial_SmartExpenseTracker.pdf `
    --pdf-engine=xelatex `
    --toc `
    --toc-depth=3 `
    -V geometry:margin=1in `
    -V fontsize=11pt `
    -V documentclass=report `
    -V lang=id `
    -V papersize=a4

if ($LASTEXITCODE -eq 0) {
    Write-Host ""
    Write-Host "========================================" -ForegroundColor Green
    Write-Host "[SUCCESS] PDF created successfully!" -ForegroundColor Green
    Write-Host "========================================" -ForegroundColor Green
    Write-Host ""
    Write-Host "Opening PDF..." -ForegroundColor Cyan
    Start-Process "Buku_Tutorial_SmartExpenseTracker.pdf"
} else {
    Write-Host ""
    Write-Host "========================================" -ForegroundColor Red
    Write-Host "[ERROR] Conversion failed!" -ForegroundColor Red
    Write-Host "========================================" -ForegroundColor Red
    Write-Host ""
    Write-Host "Possible issues:" -ForegroundColor Yellow
    Write-Host "1. MiKTeX not installed properly"
    Write-Host "2. Missing LaTeX packages (will auto-install on first run)"
    Write-Host "3. Error in Markdown file"
}

Write-Host ""
Read-Host "Press Enter to exit"
