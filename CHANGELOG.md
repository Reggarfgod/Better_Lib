ChangeLog
# [NEW] [Version:3.0.0]

Minecraft Version: 1.20.1, 1.21.1, 1.21.11, 26.1, 26.3, 26.4 ( Fabric, NeoForge and Forge )
Date: Dec 27, 2026

The Update will be live soon :- https://www.curseforge.com/minecraft/mc-mods/better-library
checkout full changelogs with image on discord :- https://discord.gg/JBFNW3wdTm

## What's New

- **Minecraft 26.4 Support**: Added full multi-loader support for Minecraft **26.4** across Fabric, NeoForge, and Forge.
- **Unified Versioning**: All supported Minecraft versions (`1.20.1`, `1.21.1`, `1.21.11`, `26.1`, `26.3`, `26.4`) and loaders now share version `3.0.0`.

## Fixed

- **Minecraft 26.4 Command Registration Crash**: Fixed a crash when loading a world on Minecraft 26.4 caused by `WelcomePopupCommands` using Brigadier's raw `StringArgumentType` instead of `net.minecraft.commands.arguments.StringArgument` (`Invalid argument type: string()`).

------------------------------------------------------------------------------------------------------------
# [OLD] [Version:1.0.113]

Minecraft Version: 1.20.1, 1.21.1, 1.21.11, 26.1, 26.3 ( Fabric, NeoForge and Forge )
Date: Dec 2026

The Update will be live soon :- https://www.curseforge.com/minecraft/mc-mods/better-library
checkout full changelogs with image on discord :- https://discord.gg/JBFNW3wdTm

## What's New

- **Welcome Popup Messages**: Added a customizable welcome popup system to show helpful messages, links, and news when players join a world or start up the game.
- **Modern Settings Menu**: Redesigned in-game config screens with clean buttons, sliders, color pickers, and smooth animations.
- **Manage Other Mod Settings**: Conveniently view and change configuration options for your other installed mods in one simple screen.
- **Minecraft 26.3 Multi-Loader Support**: Added support for Minecraft 26.3 across Fabric, NeoForge, and Forge.

## Fixed

- **Villager & Workstation Fixes**: Fixed custom villager professions, job workstations, and custom trades so villagers work properly and trade reliably across loaders.
- **Multi-Loader Compatibility**: Fixed issues and improved stability across Fabric, Forge, and NeoForge on Minecraft 1.20.1, 1.21.1, 1.21.11, 26.1, and 26.3.
- **User Interface Polish**: Fixed text box inputs, visual styling, and overall responsiveness.

------------------------------------------------------------------------------------------------------------
# [OLD] [Version:1.0.112]

Minecraft Version: 1.20.1, 1.21.1, 1.21.11, 26.1 ( Fabric, NeoForge and Forge )

The Update will be live soon :- https://www.curseforge.com/minecraft/mc-mods/better-library
checkout full changelogs with image on discord :- https://discord.gg/JBFNW3wdTm

## Added / Improved

- **Multi-Version Project Architecture**: Transitioned the repository into organized version-based subprojects for 1.20.1 (`forge`, `fabric`), 1.21.1 (`neoforge`, `fabric`, `forge`), 1.21.11 (`neoforge`, `fabric`, `forge`), and 26.1+ (`neoforge`, `fabric`, `forge`).
- **Unified Root Build**: Centralized `settings.gradle`, `build.gradle`, and `gradle.properties` across Java 17, 21, and 25.
- **Shared Common Module**: Shared common resources (textures, lang files, branding assets, logos, and config models) seamlessly linked to all loaders.
- **Other Mod Configuration Support**: Added `OtherModConfigsScreen` to browse, edit, and save configurations of other installed mods (including nested categories, `.toml` saving, reload dispatching, and operator level 2 server lock checks).
- **Modern Configuration Dashboard**: Two-column dashboard with category sidebar, search filter, scope switching (Client, Common, Server), scenic background, and crisp anti-aliased UI cards.
- **Hybrid Input Controls**: Added boolean pill switches, int/float sliders with right-click numeric input, enum/dropdown selectors, hex color picker, and full cursor-navigable text boxes.
- **Multi-Loader Refactoring**: Renamed UI components (`BetterScreenBase`, `BetterWidgetBase`, `BetterIcons`, `BetterLibConfigScreen`) with native adapters for NeoForge (`ModConfigAdapter`), Forge (`ForgeModConfigAdapter`), and Fabric (`FabricModHelper`).
