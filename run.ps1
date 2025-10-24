# RideSharing Application Runner for PowerShell
Write-Host "========================================" -ForegroundColor Cyan
Write-Host "  RideSharing Application - Launcher" -ForegroundColor Cyan
Write-Host "========================================" -ForegroundColor Cyan
Write-Host ""

# Set Java 17
$env:JAVA_HOME = 'C:\Program Files\Java\jdk-17.0.1'
$env:PATH = "$env:JAVA_HOME\bin;$env:PATH"

Write-Host "Using Java:" -ForegroundColor Green
java -version
Write-Host ""

# Check if target directory exists, if not need to compile first
if (-not (Test-Path "target\classes\com\ridesharing\RideSharingApplication.class")) {
    Write-Host "First time run - this will take a moment..." -ForegroundColor Yellow
    Write-Host ""
}

Write-Host "Starting RideSharing Application..." -ForegroundColor Green
Write-Host "Once started, open: http://localhost:8080" -ForegroundColor Yellow
Write-Host ""
Write-Host "Press Ctrl+C to stop the application" -ForegroundColor Yellow
Write-Host "========================================" -ForegroundColor Cyan
Write-Host ""

# Run using java directly on compiled classes
if (Test-Path "target\classes") {
    Set-Location "target\classes"
    java com.ridesharing.RideSharingApplication
} else {
    Write-Host "ERROR: Project not compiled. Please install Maven first." -ForegroundColor Red
    Write-Host ""
    Write-Host "Quick fix:" -ForegroundColor Yellow
    Write-Host "1. Open this file in VS Code: src\main\java\com\ridesharing\RideSharingApplication.java" -ForegroundColor White
    Write-Host "2. Right-click anywhere in the file" -ForegroundColor White
    Write-Host "3. Select 'Run Java'" -ForegroundColor White
    Write-Host ""
    Write-Host "OR install Maven from: https://maven.apache.org/download.cgi" -ForegroundColor White
    pause
}
