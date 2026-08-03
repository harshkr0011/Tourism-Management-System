@echo off
cd /d "%~dp0"
echo Starting Automated Installer for Maven, Java JDK, and Database...
powershell -ExecutionPolicy Bypass -File "%~dp0install_all.ps1"
pause
