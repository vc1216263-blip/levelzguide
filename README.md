# LevelZ Guide

Fabric client/server companion mod for **LevelZ** on Minecraft **26.3**.

## Features

- **Guide Book** – craftable book (book + lapis) or press **G** to open a skill overview screen.
- **Real LevelZ checks** – blocks mining that you lack the required skill level for, with a clear message.
- **Tooltips** – locked items show the skill requirements in red.
- **HUD** – small top-left overlay with overall LevelZ level and available skill points.
- **Config** – Cloth Config / Mod Menu toggles for announcements, sounds, tooltips and HUD.
- **Sounds** – optional lock feedback sound.

## Requirements (runtime)

- Minecraft 26.3
- Fabric Loader ≥ 0.20.1
- Fabric API
- Cloth Config
- **LevelZ** 2.1.0+26.3 (and its dependency LibZ)
- Mod Menu (optional)

## Build

Push triggers GitHub Actions. Download the **levelzguide** artifact from the Actions run.

Or locally (Java 25 required):

```bash
gradle wrapper --gradle-version 9.6.0
./gradlew build --no-daemon
```

## Notes

- Uses official Mojang mappings (required for 26.x).
- LevelZ integration goes through `LevelManagerAccess` / `LevelManager`.
