# Changelog

All notable changes to this project are documented in this file.

The format is based on [Keep a Changelog](https://keepachangelog.com/en/1.1.0/),
and this project adheres to [Semantic Versioning](https://semver.org/spec/v2.0.0.html).

## [Unreleased]

## [1.4.1] - 2026-12-25

### Added

- A Discord link in Mod Menu, which also shows in the mod's settings with OneConfig 1.13.0 or newer.

### Changed

- The Discord button in the Support category now opens the invite directly.

## [1.4.0] - 2026-12-24

### Added

- A Support category in the settings, with links to Discord, the bug tracker, Ko-fi and my other mods, plus a button that copies debug info for bug reports.

## [1.3.1] - 2026-12-20

### Changed

- Now needs Fabric Loader 0.19.5 or newer, or 0.20.1 or newer on 26.4.

## [1.3.0] - 2026-12-18

### Changed

- Now needs OneConfig 1.12.1 or newer.
- The 26.4 build now targets 26.4.1.

### Removed

- Dropped support for Minecraft 1.21.4 to 1.21.10.

## [1.2.1] - 2026-12-11

### Changed

- The favorite slot key now starts unbound. Set it in the OneConfig settings. If you already use Favorita, your current bind stays.

## [1.2.0] - 2026-12-09

### Added

- Works on Minecraft 26.4, where it needs OneConfig 1.11.2 or newer.

## [1.1.0] - 2026-11-21

### Changed

- Updated to OneConfig 1.9.0, which needs PolyCompose installed.

## [1.0.0] - 2026-11-08

### Added

- You can stop the favorite slot key from unlocking your held hotbar slot while no inventory is open, so slots only unlock from an inventory.
- You can pick the lock's tint color, hide the padlock, and choose whether hotbar locks always show, show for a few seconds when used, or never show.
- Sounds can be turned off, and the locked slot warning can be a notification, a chat message or nothing.
- Added `/favorita` to open the settings and `/favorita clear` to unlock every slot in the current world or server.

### Changed

- Favorita now runs on OneConfig and needs it installed. All of its settings are in the OneConfig menu.
- The favorite slot key is a OneConfig keybind. It still shows up in Minecraft's Controls menu, and it can be a mouse button or a key combination.
- Each singleplayer world now has its own locked slots. Before, every world shared one set. A world you play for the first time after updating starts with that old shared set.
- Locked slots are now kept safe from number key and offhand swaps, and from double-clicks that gather matching items. The double-click protection can be turned off.
- Shift-clicking and dragging stacks skip locked slots, so items go to the next free slot instead.
- Locked slots move from `Deftu/favorita.json` to `config/Favorita/favorites.json` on first launch.
- Supports Minecraft 1.21 to 1.21.1, 1.21.4, 1.21.5, 1.21.8, 1.21.10, 1.21.11 and 26.1 to 26.3 on Fabric, and 1.8.9 on Ornithe.
- Favorita is now licensed under AGPL-3.0-or-later.

### Removed

- Dropped support for Forge, NeoForge and Minecraft 1.12.2 to 1.20.6.

## [0.5.1] - 2024-07-26

### Fixed

- Fixed crashes on 1.16.5 to 1.19.2

## [0.5.0] - 2024-07-26

### Changed

- The locked slot warning is now drawn with Textualizer

### Fixed

- Fixed a crash on 1.20.1 to 1.20.6

## [0.4.0] - 2024-06-29

### Added

- Added Indonesian translations

### Fixed

- Shift-clicking the bin slot no longer clears favorited items

## [0.3.0] - 2024-06-29

### Added

- Lock hotbar slots without opening your inventory by pressing the keybind
- Hotbar slots show an overlay when you try to drop a locked one or unlock it

## [0.2.1] - 2024-06-29

### Added

- Added German, Greek, upside down English, French, Hebrew, Hungarian, Dutch and Portuguese translations

## [0.2.0] - 2024-06-28

### Changed

- Locked slots show a lock icon instead of a border

## [0.1.1] - 2024-06-28

### Fixed

- Fixed the mod not loading on 1.8.9 and 1.12.2

## [0.1.0] - 2024-06-25

### Added

- First release
