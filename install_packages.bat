@echo off
echo ========================================
echo INSTALL LATEX PACKAGES
echo ========================================
echo.
echo This will pre-install common LaTeX packages
echo needed for PDF conversion.
echo.
echo Please wait, this may take 5-10 minutes...
echo.

set PATH=%PATH%;%LOCALAPPDATA%\Programs\MiKTeX\miktex\bin\x64

REM Install common packages
echo Installing geometry...
mpm --install=geometry

echo Installing hyperref...
mpm --install=hyperref

echo Installing fontspec...
mpm --install=fontspec

echo Installing xcolor...
mpm --install=xcolor

echo Installing tocloft...
mpm --install=tocloft

echo Installing enumitem...
mpm --install=enumitem

echo Installing fancyhdr...
mpm --install=fancyhdr

echo Installing titlesec...
mpm --install=titlesec

echo Installing booktabs...
mpm --install=booktabs

echo.
echo ========================================
echo [DONE] Packages installed!
echo ========================================
echo.
echo Now you can run convert_simple.bat
echo and it should be much faster!
echo.

pause
