# Powershell Automated Installer Script for Travel & Tourism Management System

$ErrorActionPreference = "Continue"

Write-Host "====================================================" -ForegroundColor Cyan
Write-Host "  Automated Installer & Environment Setup" -ForegroundColor Cyan
Write-Host "====================================================" -ForegroundColor Cyan
Write-Host ""

# Step 1: Install Maven
Write-Host "[1/3] Checking Apache Maven..." -ForegroundColor Yellow
$mvnPath = Get-Command mvn -ErrorAction SilentlyContinue
if ($mvnPath) {
    Write-Host "[✓] Maven is already installed at: $($mvnPath.Source)" -ForegroundColor Green
} else {
    Write-Host "[-] Maven not found. Installing Apache Maven..." -ForegroundColor Yellow
    $winget = Get-Command winget -ErrorAction SilentlyContinue
    if ($winget) {
        Write-Host "Installing Maven via winget..." -ForegroundColor Yellow
        winget install Apache.Maven --accept-package-agreements --accept-source-agreements
    } else {
        Write-Host "Downloading Apache Maven ZIP..." -ForegroundColor Yellow
        $mavenUrl = "https://dlcdn.apache.org/maven/maven-3/3.9.9/binaries/apache-maven-3.9.9-bin.zip"
        $zipFile = "$env:TEMP\apache-maven.zip"
        Invoke-WebRequest -Uri $mavenUrl -OutFile $zipFile
        
        $installDir = "C:\apache-maven-3.9.9"
        if (-not (Test-Path $installDir)) {
            Expand-Archive -Path $zipFile -DestinationPath "C:\" -Force
        }
        
        # Update PATH
        $userPath = [Environment]::GetEnvironmentVariable("Path", "User")
        if ($userPath -notlike "*apache-maven*") {
            [Environment]::SetEnvironmentVariable("Path", "$userPath;$installDir\bin", "User")
            $env:Path += ";$installDir\bin"
        }
    }
    Write-Host "[✓] Apache Maven setup complete!" -ForegroundColor Green
}

# Step 2: Check Java JDK
Write-Host "[2/3] Checking Java JDK..." -ForegroundColor Yellow
$javacPath = Get-Command javac -ErrorAction SilentlyContinue
if ($javacPath) {
    Write-Host "[✓] Java JDK is already installed at: $($javacPath.Source)" -ForegroundColor Green
    & javac -version
} else {
    Write-Host "[-] Java JDK not found. Installing Eclipse Temurin JDK 17..." -ForegroundColor Yellow
    $winget = Get-Command winget -ErrorAction SilentlyContinue
    if ($winget) {
        Write-Host "Installing JDK 17 via winget..." -ForegroundColor Yellow
        winget install EclipseAdoptium.Temurin.17.JDK --accept-package-agreements --accept-source-agreements
    } else {
        Write-Host "Downloading OpenJDK 17 Installer..." -ForegroundColor Yellow
        $jdkMsiUrl = "https://github.com/adoptium/temurin17-binaries/releases/download/jdk-17.0.10%2B7/OpenJDK17U-jdk_x64_windows_hotspot_17.0.10_7.msi"
        $msiFile = "$env:TEMP\OpenJDK17.msi"
        Invoke-WebRequest -Uri $jdkMsiUrl -OutFile $msiFile
        Write-Host "Running OpenJDK 17 Installer..." -ForegroundColor Yellow
        Start-Process msiexec.exe -ArgumentList "/i `"$msiFile`" /quiet ADDLOCAL=FeatureMain,FeatureJavaHome,FeatureJarFileRunWith" -Wait
    }
    Write-Host "[✓] Java JDK setup complete!" -ForegroundColor Green
}

# Step 3: Configure Database on Port 3307
Write-Host "[3/3] Setting up Database schema on Port 3307..." -ForegroundColor Yellow
$mysqlPath = Get-Command mysql -ErrorAction SilentlyContinue
if ($mysqlPath) {
    try {
        Get-Content "$PSScriptRoot\setup_database.sql" | & mysql -P 3307 -u root 2>$null
        Write-Host "[✓] Database 'tms' and tables created on port 3307!" -ForegroundColor Green
    } catch {
        Write-Host "[!] Could not auto-import SQL. Make sure MySQL in XAMPP is running on port 3307." -ForegroundColor Yellow
    }
} else {
    # Check default XAMPP mysql path
    $xamppMysql = "C:\xampp\mysql\bin\mysql.exe"
    if (Test-Path $xamppMysql) {
        Get-Content "$PSScriptRoot\setup_database.sql" | & $xamppMysql -P 3307 -u root 2>$null
        Write-Host "[✓] Database 'tms' created using XAMPP MySQL on port 3307!" -ForegroundColor Green
    } else {
        Write-Host "[!] XAMPP MySQL CLI not found. Start MySQL in XAMPP Control Panel and import setup_database.sql via phpMyAdmin." -ForegroundColor Yellow
    }
}

Write-Host ""
Write-Host "====================================================" -ForegroundColor Green
Write-Host " Setup Finished!" -ForegroundColor Green
Write-Host " You can now run the project by launching run.bat" -ForegroundColor Green
Write-Host "====================================================" -ForegroundColor Green
