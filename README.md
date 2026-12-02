# Slovak Minecraft Block Deletion Mod

Slovak Block Eraser is a Fabric Minecraft mod that lets players delete targeted blocks by using Slovak block names through an in-game command. This Minecraft mod currently recognizes Slovak names for stone, diamond, gold, iron, wood, grass, gravel, water, and lava-related mappings.

## Install

1. Install Minecraft 26.3.
2. Install Java 25 or newer.
3. Install Fabric Loader 0.20.1 or newer.
4. Install Fabric API for Minecraft 26.3.
5. Place the compiled mod JAR file in the Minecraft `mods` folder.
6. Start Minecraft with the Fabric profile.

## Use

1. Enter a world with permission to use commands.
2. Aim at a block within 5 blocks of your player.
3. Run:
   `/deleteblock`
4. If the targeted block matches a supported Slovak block name, the mod destroys it and drops its normal items.
5. The command reports whether the block was deleted, whether the targeted block has no matching Slovak name, or whether no block was targeted.

Supported Slovak names include:

- `kameň` for stone
- `diamant` for diamond block
- `zlato` for gold block
- `železo` for iron block
- `drevo` for oak log
- `tráva` for grass block
- `štrk` for water
- `lava` for lava

The mod does not currently provide voice recognition. Slovak words are represented by the supported mappings used when the `/deleteblock` command checks the targeted block.

---

More Minecraft mod projects by EnderDevelopment: https://github.com/EnderDevelopment

Project page: https://dash.enderdevelopment.com/community/4f5d3a59-007e-4b61-9d7c-83e8e0462b67?utm_source=github&utm_medium=readme&utm_campaign=auto_publish&utm_content=4f5d3a59-007e-4b61-9d7c-83e8e0462b67
