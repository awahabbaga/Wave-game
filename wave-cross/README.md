# Wave Game - libGDX Cross-Platform Version

A cross-platform version of the Wave game using libGDX framework, supporting desktop, Android, iOS, and web platforms.

## Features

- **Cross-Platform**: Runs on Desktop (Windows, macOS, Linux), Android, iOS, and Web
- **Player Movement**: WASD or arrow keys for movement
- **Enemy AI**: Enemies that chase the player
- **Scoring System**: Points increase over time (pauses when game is paused)
- **Health System**: Player health with power-ups for healing
- **Pause Functionality**: Press P to pause/unpause the game
- **Trail Effects**: Visual trail following the player
- **Collision Detection**: Player vs enemies and power-ups

## Project Structure

```
wave-cross/
├── core/               # Core game logic (shared across platforms)
├── desktop/            # Desktop launcher (LWJGL3)
├── android/            # Android project files
├── html/               # HTML5/GWT web version
└── ios/                # iOS project files (RoboVM)
```

## Building and Running

### Prerequisites

- Java 8 or higher
- Gradle (included with wrapper)

### Desktop Version

```bash
./gradlew desktop:run
```

### Android Version

```bash
./gradlew android:assembleDebug
```

### HTML5 Web Version

```bash
./gradlew html:superDev
```

### iOS Version

```bash
./gradlew ios:launchIPhoneSimulator
```

## Game Controls

- **Movement**: WASD or Arrow Keys
- **Pause**: P key
- **Restart**: R key (when game over)
- **Exit**: ESC key

## Development

The core game logic is in the `core` module, making it easy to share code across all platforms. Each platform has its own launcher that initializes the libGDX application with platform-specific configurations.

### Adding New Features

1. Add game logic to the `core` module
2. Platform-specific code goes in respective platform modules
3. Assets should be placed in the `assets` folder

## Next Steps

1. Add proper font rendering for HUD
2. Implement more enemy types (FastEnemy, SmartEnemy)
3. Add sound effects and music
4. Implement level progression
5. Add particle effects
6. Create proper sprites instead of colored rectangles
