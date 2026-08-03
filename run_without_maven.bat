@echo off
cd /d "%~dp0"

echo ====================================================
echo Running Travel & Tourism Management System
echo ====================================================
echo.

where javac >nul 2>&1
if errorlevel 1 (
    echo [ERROR] Java JDK is not installed or not added to PATH.
    echo Please install Java JDK or install Maven.
    pause
    exit /b 1
)

echo [1/3] Creating output directory...
if not exist bin mkdir bin

echo [2/3] Compiling source files...
javac -encoding UTF-8 -d bin src/*.java
if errorlevel 1 (
    echo [ERROR] Compilation failed.
    pause
    exit /b 1
)

echo [3/3] Copying assets...
if not exist bin\ICONS xcopy src\ICONS bin\ICONS\ /E /I /Y >nul 2>&1
if not exist bin\Image xcopy src\Image bin\Image\ /E /I /Y >nul 2>&1

echo.
echo Starting application...
java -cp "bin;lib/*;target/classes" Splash
pause
