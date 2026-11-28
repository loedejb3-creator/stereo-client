# Stereo Client

A free, open-source Minecraft 1.21.1 client mod for **Fabric**, **NeoForge** and **Forge**.

## Features (v1)
- **Zoom** (hold `C`) - smooth OptiFine-style zoom, configurable factor
- **Fullbright** (toggle `G`) - see in the dark
- **FPS counter** HUD
- **CPS counter** HUD (left + right clicks)
- **Coordinates HUD** with facing direction
- **Keystrokes HUD** (WASD, mouse buttons with live CPS, space bar)
- **Hit delay fix** - 1.7-style responsive hits

All HUD modules can be toggled in `config/stereo-client.json`.

## Install
1. Drop the jar for your loader into `.minecraft/mods`
2. Install [Fabric Loader](https://fabricmc.net/use/) + [Fabric API](https://modrinth.com/mod/fabric-api), or NeoForge 21.1.x, or Forge 52.1.x

## Building
```
./gradlew :fabric:build :neoforge:build   # Fabric + NeoForge
(cd forge && ./gradlew build)             # Forge (separate Gradle build)
```
Jars land in `<loader>/build/libs/`. GitHub Actions builds all three automatically on every push.

## License
MIT - free forever.
