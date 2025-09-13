#!/bin/bash

# Cross-platform Wave Game Launcher for Unix/Linux/macOS

echo "Wave Game - Multiplatform Launcher"
echo "==================================="

# Check if Java is installed
if ! command -v java &> /dev/null; then
    echo "Error: Java is not installed or not in PATH"
    echo "Please install Java 8 or higher to run the Wave Game"
    exit 1
fi

# Display Java version
echo "Java version:"
java -version

echo ""
echo "Starting Wave Game..."

# Launch the multiplatform game launcher
java -cp . GameLauncher

echo "Game exited. Thank you for playing!"
