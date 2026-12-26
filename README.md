<div align="center">

<img src="docs/title.png" width="520" alt="focusHUD" />

**Smooth automatic HUD dimming for Minecraft (Fabric, Quilt, NeoForge, Forge 1.20.1)**

[English](README.md) | [Русский](README.ru.md)

![Loaders](https://img.shields.io/badge/loaders-Fabric%20|%20Quilt%20|%20NeoForge%20|%20Forge%201.20.1-dbd0b4?style=flat-square)
![Minecraft](https://img.shields.io/badge/minecraft-1.20.1%20|%201.21.x%20|%2026.x-5b8731?style=flat-square)
![Client](https://img.shields.io/badge/side-client-4f9ec4?style=flat-square)
![License](https://img.shields.io/badge/license-All%20Rights%20Reserved-b06c1e?style=flat-square)

</div>

Keeps your screen clean by smoothly dimming the HUD when you are idle or when the game window loses focus. Runs on the client in singleplayer and multiplayer.

## Showcase

| Auto Fade-Out | Instant Wake-Up |
| :---: | :---: |
| ![Auto Fade-Out](docs/fade_out.gif) | ![Instant Wake-Up](docs/wake_up.gif) |

| Always Dim (40%) | Dimming Levels |
| :---: | :---: |
| ![Always Dim](docs/always_dim.gif) | ![Dimming Levels](docs/dim_levels.gif) |

### Settings

<p align="center">
  <img src="docs/settings.png" width="640" alt="focusHUD settings" />
</p>

## Features

- Smooth, separate fade-out and fade-in durations
- Configurable inactivity delay and dimmed visibility (`5%` to `100%`)
- 11 easing curves (default: `Smoothstep`)
- Optional dimming when the window loses focus
- Always-dim mode for a consistently quiet HUD
- Selectable mouse click, hotbar change, and interface key triggers
- Optional vanilla-only mode to leave modded overlays untouched
- In-game settings via optional **YetAnotherConfigLib (YACL)** (plus **Mod Menu** on Fabric/Quilt) with animated previews
- English and Russian translations

## Downloads

| Minecraft | Fabric / Quilt | NeoForge | Forge / Legacy NeoForge | Java |
| --- | --- | --- | --- | :---: |
| `26.4`, `26.4.1` | `focushud-1.2.0+mc26.4.jar` | `focushud-1.2.0+mc26.4-neoforge.jar` | - | 25 |
| `26.3` | `focushud-1.2.0+mc26.3.jar` | `focushud-1.2.0+mc26.3-neoforge.jar` | - | 25 |
| `26.2` | `focushud-1.2.0+mc26.2.jar` | `focushud-1.2.0+mc26.2-neoforge.jar` | - | 25 |
| `26.1` - `26.1.2` | `focushud-1.2.0+mc26.1.jar` | `focushud-1.2.0+mc26.1-neoforge.jar` | - | 25 |
| `1.21.11` | `focushud-1.2.0+mc1.21.11.jar` | `focushud-1.2.0+mc1.21.11-neoforge.jar` | - | 21 |
| `1.21.4` | `focushud-1.2.0+mc1.21.4.jar` | `focushud-1.2.0+mc1.21.4-neoforge.jar` | - | 21 |
| `1.21.1` | `focushud-1.2.0+mc1.21.1.jar` | `focushud-1.2.0+mc1.21.1-neoforge.jar` | - | 21 |
| `1.20.1` | `focushud-1.2.0+mc1.20.1.jar` | - | `focushud-1.2.0+mc1.20.1-forge.jar` | 17 |

No required dependencies beyond the mod loader. Mod Menu (Fabric/Quilt) and YACL are optional.

- **Quilt**: use the Fabric JAR (`fabricloader >=0.19.0` on `26.x`, compatible with Quilt Loader `0.30.2+`).
- **Forge 1.20.1**: `focushud-1.2.0+mc1.20.1-forge.jar` supports both Minecraft Forge `47.4.x` and legacy NeoForge `1.20.1` (`47.1.x`).

## Settings

Open **Mod Menu -> focusHUD -> Configure** (Fabric/Quilt), **Mods -> focusHUD -> Config** (NeoForge/Forge), or edit `config/focushud.json`:

| Option | Default | Description |
| --- | :---: | --- |
| `enabled` | `true` | Enable smooth HUD dimming |
| `alwaysDim` | `false` | Keep the HUD dimmed at all times |
| `fadeWhenUnfocused` | `true` | Dim immediately when the window loses focus |
| `dimAlpha` | `0.4` | Visibility while dimmed (`40%`) |
| `inactivityDelaySeconds` | `8` | Delay before auto dimming starts |
| `fadeDurationSeconds` | `2` | Fade-out duration (`0` is instant) |
| `fadeInDurationSeconds` | `0.4` | Fade-in duration (`0` is instant) |
| `fadeAnimation` | `SMOOTHSTEP` | Animation curve |
| `countMouseClicks` | `true` | Attack, use, and pick-block wake the HUD |
| `countHotbarChanges` | `true` | Hotbar keys and scrolling wake the HUD |
| `countHudKeys` | `true` | Inventory, drop, swap, chat, command, and tab wake the HUD |
| `vanillaOnly` | `false` | Dim only Minecraft's built-in HUD |

## Companion API

Client mods can call `com.lyphodium.focushud.api.FocusHudApi.signalActivity()` to wake the HUD after their own overlay activity.

## License

All Rights Reserved (Source-Available), see [LICENSE](LICENSE). Copyright (c) 2026 Ambar-Bochka Team.
