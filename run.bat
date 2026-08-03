@echo off
setlocal EnableDelayedExpansion
cd /d "%~dp0"

echo ====================================================
echo  Travel with Nexus - Launcher
echo ====================================================
echo.

set "MVN_CMD="

REM Check 0: Exact User Path (maven-mvnd)
if exist "C:\Users\Rakul\Downloads\maven-mvnd-1.0.6-windows-amd64\maven-mvnd-1.0.6-windows-amd64\bin\mvn.cmd" (
    set "MVN_CMD=C:\Users\Rakul\Downloads\maven-mvnd-1.0.6-windows-amd64\maven-mvnd-1.0.6-windows-amd64\bin\mvn.cmd"
    echo [✓] Found Maven at: !MVN_CMD!
    goto :FOUND_MVN
)
if exist "C:\Users\Rakul\Downloads\maven-mvnd-1.0.6-windows-amd64\maven-mvnd-1.0.6-windows-amd64\bin\mvnd.cmd" (
    set "MVN_CMD=C:\Users\Rakul\Downloads\maven-mvnd-1.0.6-windows-amd64\maven-mvnd-1.0.6-windows-amd64\bin\mvnd.cmd"
    echo [✓] Found Maven Daemon at: !MVN_CMD!
    goto :FOUND_MVN
)

REM Check 1: Is mvn on PATH?
where mvn >nul 2>&1
if !errorlevel! equ 0 (
    set "MVN_CMD=mvn"
    goto :FOUND_MVN
)

echo Checking for Maven / mvnd in Downloads...

REM Check 2: Search Downloads folder (including subdirectories for mvn.cmd or mvnd.cmd)
for /r "%USERPROFILE%\Downloads" %%F in (mvn.cmd mvnd.cmd) do (
    if exist "%%F" (
        set "MVN_CMD=%%F"
        echo [✓] Found Maven at: %%F
        goto :FOUND_MVN
    )
)

:FOUND_MVN

if "!MVN_CMD!"=="" (
    echo [!] Maven executable was not found. Switching to Direct Java runner...
    call run_without_maven.bat
    exit /b %errorlevel%
)

echo [1/3] Compiling project using Maven...
call "!MVN_CMD!" clean compile
if !errorlevel! neq 0 (
    echo [!] Maven build failed. Falling back to Direct Java runner...
    call run_without_maven.bat
    exit /b %errorlevel%
)

echo [2/3] Setting up resources...
if not exist "target\classes\ICONS" mkdir "target\classes\ICONS"
if not exist "target\classes\Image" mkdir "target\classes\Image"
xcopy src\ICONS target\classes\ICONS\ /E /I /Y > nul 2>&1
xcopy src\Image target\classes\Image\ /E /I /Y > nul 2>&1

echo [3/3] Starting Travel with Nexus...
call "!MVN_CMD!" exec:java
pause
