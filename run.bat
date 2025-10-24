@echo off
echo ========================================
echo   RideSharing Application - Launcher
echo ========================================
echo.

REM Check if Java is installed
java -version 2>NUL
if errorlevel 1 (
    echo ERROR: Java is not installed or not in PATH
    echo Please install Java 17 or higher from: https://adoptium.net/
    echo.
    pause
    exit /b 1
)

echo Java detected successfully!
echo.
echo Starting RideSharing Application...
echo This may take a moment on first run...
echo.
echo Once started, the application will be available at:
echo http://localhost:8080
echo.
echo Press Ctrl+C to stop the application
echo ========================================
echo.

REM Change to project directory
cd /d "%~dp0"

REM Check if Maven is available
where mvn >NUL 2>&1
if %ERRORLEVEL% == 0 (
    echo Using Maven...
    call mvn spring-boot:run
) else (
    echo Maven not found. Please install Maven or use your IDE to run the application.
    echo.
    echo Alternative: Right-click on RideSharingApplication.java and select "Run Java"
    echo.
    pause
)
