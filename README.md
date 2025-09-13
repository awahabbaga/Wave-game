# Wave Game - Multiplatform Edition

A thrilling dodge-the-enemies game with terrifying SmartEnemies, power-ups, and enhanced graphics. Now optimized for all major platforms!

## Features

- **Multiplatform Support**: Runs on Windows, macOS, and Linux with optimized settings for each platform
- **Enhanced Graphics**: Platform-specific rendering optimizations for best performance
- **Terrifying SmartEnemy**: AI-controlled skull enemies that hunt you down
- **Power-up System**: Health power-ups to help you survive longer
- **Pause Functionality**: Pause the game with ESC key or mouse click
- **Beautiful Player Design**: Spaceship-style player with thruster effects
- **Trail Effects**: Dynamic trail effects for all game objects

## Auteur

Abdoul Wahab Bagayoko

## System Requirements

- Java 8 or higher
- Any modern operating system (Windows, macOS, Linux)
- At least 512MB RAM
- Graphics card with basic 2D acceleration support

## Installation & Launch

### Quick Start (Any Platform)
1. Ensure Java is installed on your system
2. Download or clone this repository
3. Follow the platform-specific instructions below

### Windows
1. Double-click `launch.bat`
   - OR -
2. Open Command Prompt in the game directory
3. Run: `java -cp . GameLauncher`

### macOS
1. Double-click `launch.sh` (if configured to open with Terminal)
   - OR -
2. Open Terminal in the game directory
3. Run: `./launch.sh`
   - OR -
4. Run: `java -cp . GameLauncher`

### Linux
1. Open Terminal in the game directory
2. Run: `./launch.sh`
   - OR -
3. Run: `java -cp . GameLauncher`

### Manual Compilation (if needed)
```bash
javac *.java
java GameLauncher
```

## Fonctionnement

Cloner le depot 

```sh
git clone https://github.com/awahabbaga/Wave-game.git
cd Wave-game
```

**New Multiplatform Launch Method:**
```sh
# For Unix/Linux/macOS:
./launch.sh

# For Windows:
launch.bat

# Or direct launch:
java GameLauncher
```

**Original Method (still works):**
```sh
javac Game.java
java Game
```

## How to Play

- **Movement**: Use WASD or Arrow Keys to move your spaceship
- **Objective**: Avoid all enemies and survive as long as possible
- **Pause**: Press ESC or click the pause button
- **Health**: Collect green health power-ups to restore health
- **Enemies**: 
  - Yellow squares: Basic enemies that bounce around
  - Red squares: Fast enemies that move quickly
  - Skull enemies: Smart enemies that actively hunt you!

![Game Screenshot](https://github.com/awahabbaga/Wave-game/blob/main/Capture1.png "Enhanced Wave Game with multiplatform support")

## Platform Optimizations

The game automatically detects your operating system and applies the following optimizations:

### macOS
- Metal rendering acceleration
- Native macOS look and feel
- Apple menu bar integration
- Optimized for Retina displays

### Windows
- DirectX acceleration
- Windows native look and feel
- Enhanced font rendering
- VRAM optimization

### Linux
- OpenGL acceleration
- X11 rendering optimizations
- System font integration
- Anti-aliasing improvements

## Contenu du projet

- **GameLauncher.java**: Multiplatform launcher with OS detection and optimizations
- **Game.java**: Main game class with enhanced pause functionality
- **Player.java**: Enhanced spaceship player with thruster effects
- **SmartEnemy.java**: Terrifying skull-faced AI enemy that hunts the player
- **BasicEnemy.java**: Simple bouncing enemy
- **FastEnemy.java**: Fast-moving enemy
- **HealthPowerUp.java**: Health restoration power-up
- **Window.java**: Enhanced window class with platform-specific optimizations
- **HUD.java**: Heads-up display with pause button
- **Handler.java**: Game object management system
- **Trail.java**: Dynamic trail effects system
- **launch.sh**: Unix/Linux/macOS launch script
- **launch.bat**: Windows launch script

## Troubleshooting

### Game won't start
- Ensure Java is installed: `java -version`
- Make sure all .class files are present (run compilation if needed)
- Check that launch scripts have execute permissions (Unix/Linux/macOS)

### Poor performance
- The game automatically applies platform optimizations
- Ensure your graphics drivers are up to date
- Close other resource-intensive applications

### Graphics issues
- Try running with different Java versions
- Check graphics card drivers
- Disable hardware acceleration if needed: `java -Dsun.java2d.opengl=false GameLauncher`

## Références

- Java Swing/AWT Documentation
- Multiplatform Java Development Best Practices
- Game Development with Java
