Set-Location $PSScriptRoot

$mvnCmd = "mvn"
$mvnPath = Get-Command mvn -ErrorAction SilentlyContinue

if (-not $mvnPath) {
    $exactPath = "C:\Users\Rakul\Downloads\maven-mvnd-1.0.6-windows-amd64\maven-mvnd-1.0.6-windows-amd64\bin"
    if (Test-Path "$exactPath\mvn.cmd") {
        $mvnCmd = "`"$exactPath\mvn.cmd`""
        $env:Path += ";$exactPath"
        Write-Host "Found Maven Daemon at: $exactPath" -ForegroundColor Green
    } elseif (Test-Path "$exactPath\mvnd.cmd") {
        $mvnCmd = "`"$exactPath\mvnd.cmd`""
        $env:Path += ";$exactPath"
        Write-Host "Found Maven Daemon at: $exactPath" -ForegroundColor Green
    } else {
        $dlMaven = Get-ChildItem "$env:USERPROFILE\Downloads" -Recurse -Include "mvn.cmd","mvnd.cmd" -ErrorAction SilentlyContinue | Select-Object -First 1
        if ($dlMaven) {
            $mvnCmd = "`"$($dlMaven.FullName)`""
            $env:Path += ";$($dlMaven.DirectoryName)"
            Write-Host "Found Maven at: $($dlMaven.DirectoryName)" -ForegroundColor Green
        }
    }
}

Write-Host "Compiling project..."
& $mvnCmd clean compile

Write-Host "Setting up resources..."
mkdir -Force target/classes/ICONS | Out-Null
mkdir -Force target/classes/Image | Out-Null
Copy-Item src/ICONS/* target/classes/ICONS/ -Recurse -Force -ErrorAction SilentlyContinue
Copy-Item src/Image/* target/classes/Image/ -Recurse -Force -ErrorAction SilentlyContinue

Write-Host "Starting Travel Management System..."
& $mvnCmd exec:java
