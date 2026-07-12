@echo off
echo Testing with small file first...
echo.

set PANDOC="C:\Program Files\Pandoc\pandoc.exe"
set PATH=%PATH%;%LOCALAPPDATA%\Programs\MiKTeX\miktex\bin\x64

%PANDOC% test_small.md -o test_output.pdf --pdf-engine=xelatex --toc

if %ERRORLEVEL% EQU 0 (
    echo [SUCCESS] Test conversion worked!
    echo Now your setup is confirmed working.
    echo.
    start test_output.pdf
) else (
    echo [ERROR] Even small file failed
    echo This indicates a problem with MiKTeX installation
)

pause
