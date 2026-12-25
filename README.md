<div align="center">

<img src="docs/title.png" width="520" alt="focusHUD" />

**Smooth automatic HUD dimming for Minecraft Fabric**

[English](README.md) | [Русский](README.ru.md)

![Fabric](https://img.shields.io/badge/loader-Fabric-dbd0b4?style=flat-square)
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
- In-game settings via optional **Mod Menu** + **YetAnotherConfigLib (YACL)** with animated previews
- English and Russian translations

## Downloads

| Minecraft | File | Java |
| --- | --- | :---: |
| `26.4`, `26.4.1` | `focushud-1.1.0+mc26.4.jar` | 25 |
| `26.3` | `focushud-1.1.0+mc26.3.jar` | 25 |
| `26.2` | `focushud-1.1.0+mc26.2.jar` | 25 |
| `26.1` - `26.1.2` | `focushud-1.1.0+mc26.1.jar` | 25 |
| `1.21.11` | `focushud-1.1.0+mc1.21.11.jar` | 21 |
| `1.21.4` | `focushud-1.1.0+mc1.21.4.jar` | 21 |
| `1.21.1` | `focushud-1.1.0+mc1.21.1.jar` | 21 |
| `1.20.1` | `focushud-1.1.0+mc1.20.1.jar` | 17 |

No required dependencies beyond Fabric Loader. Mod Menu and YACL are optional.

## Settings

Open **Mod Menu -> focusHUD -> Configure** or edit `config/focushud.json`:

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
