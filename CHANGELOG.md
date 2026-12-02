# Changelog

All notable changes to Autonomous Meteors will be documented in this file.

This project adheres to Semantic Versioning.

## [1.0.0] - 2026-12-02

### Added

- Initial public release.
- Server-side Galacticraft integration.
- Autonomous meteor spawning on the Moon.
- Meteor generation without online players.
- Forge chunk loader integration.
- Dynamic detection of force-loaded chunks.
- Automatic operation after server restart when chunk loading is restored.
- Native Galacticraft meteor entities.
- Small and large meteor generation.
- Configurable meteor density multiplier.
- Area-based meteor density scaling.
- Spawn position safety validation.
- Active meteor count limitation.
- Player presence detection.
- Preservation of Galacticraft meteor damage settings.
- State-change logging.
- Debug logging for successful meteor generation.

### Compatibility

- Minecraft 1.12.2
- Minecraft Forge 14.23.5.2860
- Galacticraft 4.0.7
- ChickenChunks 2.4.2.74
- Java 8

### Known Limitations

- Autonomous spawning is limited to the Moon.
- Autonomous spawning pauses when players are present on the Moon.
- Meteor density uses a reference area model.
- Autonomous meteors use a vertical initial trajectory.
- Small force-loaded areas may have no eligible spawn positions.
- Other chunk loaders and automated harvesting have not been independently validated.