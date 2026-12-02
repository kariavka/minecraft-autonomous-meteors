# Autonomous Meteors

A server-side Galacticraft addon for Minecraft 1.12.2 that enables autonomous meteor spawning in chunk-loaded areas without requiring player presence.

## Features

- Autonomous meteor spawning on the Moon.
- Meteor generation without online players.
- Forge chunk loader integration.
- Dynamic detection of force-loaded chunks.
- Native Galacticraft meteor entities.
- Small and large meteor generation.
- Configurable meteor density.
- Area-based meteor density scaling.
- Preservation of original Galacticraft meteor damage settings.
- Spawn position validation within force-loaded areas.
- Prevention of overlapping autonomous and player-based spawning.
- Automatic operation after server restart when chunk loading is restored.
- Lightweight server tick processing.
- Server-side implementation with no custom blocks, items, or entities.

## Requirements

| Component | Version |
| --- | --- |
| Minecraft | 1.12.2 |
| Minecraft Forge | 14.23.5.2860 |
| Galacticraft | 4.0.7 |
| Java | 8 |

A compatible chunk loader is required to keep the lunar dimension and target chunks loaded.

ChickenChunks has been tested successfully.

## Installation

1. Stop your Minecraft server.
2. Download the latest JAR from [GitHub Releases](https://github.com/kariavka/minecraft-autonomous-meteors/releases).
3. Place the JAR file into the server's `mods` directory.
4. Start the server.
5. Install and activate a chunk loader on the Moon.

The addon is designed to run on the server only.

## Configuration

The configuration file is generated automatically on the first server startup:

`config/autonomousmeteors.cfg`

```properties
general {
    D:meteorDensityMultiplier=1.0
}
```

### Meteor Density Multiplier

| Value | Description |
| --- | --- |
| 0.0 | Disable autonomous meteor spawning |
| 1.0 | Default reference density |
| 3.0 | Increased meteor density |
| 10.0 | High meteor density |
| 100.0 | Maximum density, intended for testing |

Default: `1.0`

Allowed range: `0.0–100.0`

A server restart is required after configuration changes.

The addon respects the original Galacticraft meteor spawn modifier and meteor block damage settings.

## How It Works

Autonomous Meteors monitors the Moon dimension and detects chunks kept loaded through Forge chunk loading tickets.

When no players are present on the Moon, the addon generates native Galacticraft meteor entities within eligible force-loaded areas.

Meteor density is scaled according to:

- Galacticraft meteor frequency.
- Galacticraft meteor spawn modifier.
- Number of force-loaded chunks.
- Server view distance.
- Configured meteor density multiplier.

A safety margin reduces the risk of meteors affecting unloaded chunks.

When a player enters the Moon dimension, autonomous spawning pauses and Galacticraft handles normal meteor spawning.

When the last player leaves the Moon, autonomous spawning resumes automatically.

## Chunk Loading

The addon does not load chunks independently. It uses existing Forge chunk loading tickets.

For reliable meteor generation, a square chunk loading area of at least 3×3 chunks is recommended. A 5×5 area provides more eligible spawn positions.

| Loaded Area | Total Chunks | Eligible Spawn Area |
| --- | ---: | ---: |
| 1×1 | 1 | 0% |
| 3×3 | 9 | 25% |
| 5×5 | 25 | 49% |
| 7×7 | 49 | 61.7% |
| 9×9 | 81 | 69.4% |

These values are theoretical estimates based on the current 12-block safety margin and fully loaded square areas.

## Use Cases

- Autonomous lunar bases.
- Automated Meteoric Iron farming.
- Unattended resource collection.
- Persistent industrial infrastructure on the Moon.
- Integration with automated mining systems such as the Mekanism Digital Miner.

## Logging

The addon uses the `AutonomousMeteors` logger.

INFO messages report initialization, dimension loading, and changes in force-loaded chunks or player presence.

DEBUG messages report successful meteor generation, including meteor size and coordinates.

Example:

```text
[AutonomousMeteors]: Autonomous Meteors 1.0.0 initialized
[AutonomousMeteors]: Moon dimension loaded
[AutonomousMeteors]: Moon dimension: -28, forced chunks: 25, players: 0
[AutonomousMeteors]: Autonomous meteor spawned: size=1, x=-265.64, z=1209.04
```

## Compatibility

Tested with:

- Minecraft 1.12.2
- Minecraft Forge 14.23.5.2860
- Galacticraft 4.0.7
- ChickenChunks 2.4.2.74
- Java 8
- Dedicated Linux Minecraft server

Other Forge-compatible chunk loaders may work but have not been individually tested.

## Limitations

- Autonomous spawning is currently limited to the Moon.
- Autonomous spawning pauses when any player is present on the Moon.
- Meteor density is based on a reference area model rather than an exact reproduction of Galacticraft's spatial distribution.
- Autonomous meteors use a vertical initial trajectory.
- Small or irregularly shaped force-loaded areas may have limited eligible spawn positions.
- Meteor impacts may damage machines, chunk loaders, and infrastructure when Galacticraft meteor block damage is enabled.
- Autonomous entity spawning has been verified. End-to-end impact and automated harvesting have not been independently validated for this release.

## Building from Source

### Prerequisites

- Java Development Kit 8
- Git
- Galacticraft 4.0.7

### Clone the Repository

```bash
git clone https://github.com/kariavka/minecraft-autonomous-meteors.git
cd minecraft-autonomous-meteors
```

### Dependencies

Create the local dependency directory:

```bash
mkdir -p libs
```

Place the Galacticraft JAR at:

```text
libs/Galacticraft-1.12.2-4.0.7.jar
```

### Build

```bash
./gradlew build
```

Alternatively:

```bash
make build
```

The compiled JAR is generated at:

```text
build/libs/autonomous-meteors-1.12.2-1.0.0.jar
```

## Contributing

Contributions, bug reports, and feature requests are welcome.

Please use [GitHub Issues](https://github.com/kariavka/minecraft-autonomous-meteors/issues) to report bugs or suggest improvements.

## License

This project is licensed under the [MIT License](LICENSE).

Copyright (c) 2026 Artem Kariavka.

## Acknowledgements

- [Minecraft Forge](https://github.com/MinecraftForge/MinecraftForge)
- [Galacticraft](https://github.com/TeamGalacticraft/Galacticraft)
- [ChickenChunks](https://github.com/TheCBProject/ChickenChunks)

Autonomous Meteors is an independent addon and is not officially affiliated with Minecraft, Minecraft Forge, Galacticraft, or ChickenChunks.