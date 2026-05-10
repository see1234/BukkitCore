# BukkitCore

Core library/plugin for a Minecraft server. This project looks like a shared base used by other plugins in this workspace.

## Preview
No screenshots are currently stored in this repository.

## Stack
- Java 17
- Gradle
- Paperweight userdev
- Paper/Spigot 1.20.1

## Purpose
- Shared commands and abstractions
- Common server-side utilities
- Base functionality for dependent plugins

## Dependencies
- LuckPerms
- Additional local jars from `libs/`

## Build
```bash
gradlew build
```

## Notes Before Publishing
- This project is a good GitHub candidate because other plugins depend on it.
- `settings.gradle` still contains the old name `BF`; it is worth renaming later for consistency.
