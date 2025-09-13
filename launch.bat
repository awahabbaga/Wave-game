@echo off
REM Cross-platform Wave Game Launcher for Windows

echo Wave Game - Multiplatform Launcher
echo ===================================

REM Check if Java is installed
java -version >nul 2>&1
if %errorlevel% neq 0 (
    echo Error: Java is not installed or not in PATH
    echo Please install Java 8 or higher to run the Wave Game
    pause
    exit /b 1
)

REM Display Java version
echo Java version:
java -version

echo.
echo Starting Wave Game...

REM Launch the multiplatform game launcher
java -cp . GameLauncher

echo Game exited. Thank you for playing!
pause
