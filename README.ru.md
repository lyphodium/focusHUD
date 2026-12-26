<div align="center">

<img src="docs/title.png" width="520" alt="focusHUD" />

**Плавное автоматическое приглушение HUD для Minecraft (Fabric, Quilt, NeoForge, Forge 1.20.1)**

[English](README.md) | [Русский](README.ru.md)

![Loaders](https://img.shields.io/badge/loaders-Fabric%20|%20Quilt%20|%20NeoForge%20|%20Forge%201.20.1-dbd0b4?style=flat-square)
![Minecraft](https://img.shields.io/badge/minecraft-1.20.1%20|%201.21.x%20|%2026.x-5b8731?style=flat-square)
![Client](https://img.shields.io/badge/side-client-4f9ec4?style=flat-square)
![License](https://img.shields.io/badge/license-All%20Rights%20Reserved-b06c1e?style=flat-square)

</div>

Делает экран чище, плавно приглушая HUD во время бездействия или потери фокуса окна. Работает на клиенте в одиночной игре и на серверах.

## Демонстрация

| Автоматическое приглушение | Быстрый возврат |
| :---: | :---: |
| ![Автоматическое приглушение](docs/fade_out.gif) | ![Быстрый возврат](docs/wake_up.gif) |

| Всегда приглушён (40%) | Уровни видимости |
| :---: | :---: |
| ![Всегда приглушён](docs/always_dim.gif) | ![Уровни видимости](docs/dim_levels.gif) |

### Настройки

<p align="center">
  <img src="docs/settings.ru.png" width="640" alt="Настройки focusHUD" />
</p>

## Возможности

- Отдельные настройки длительности приглушения и возврата
- Настраиваемая задержка бездействия и видимость HUD (от `5%` до `100%`)
- 11 кривых анимации (по умолчанию: `Smoothstep`)
- Приглушение при потере фокуса окном игры
- Режим постоянного приглушения
- Выбор источников активности: клики мышью, смена слота хотбара, клавиши интерфейса
- Режим совместимости только для ванильного HUD
- Настройки через опциональный **YetAnotherConfigLib (YACL)** (и **Mod Menu** на Fabric/Quilt) с анимированными превью
- Русский и английский языки

## Скачать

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

Обязательных зависимостей кроме загрузчика модов нет. Mod Menu (Fabric/Quilt) и YACL опциональны.

- **Quilt**: используйте Fabric JAR (`fabricloader >=0.19.0` на `26.x`, совместимо с Quilt Loader `0.30.2+`).
- **Forge 1.20.1**: `focushud-1.2.0+mc1.20.1-forge.jar` работает и на Minecraft Forge `47.4.x`, и на legacy NeoForge `1.20.1` (`47.1.x`).

## Настройки

Открываются в **Mod Menu -> focusHUD -> Configure** (Fabric/Quilt), **Mods -> focusHUD -> Config** (NeoForge/Forge) либо в файле `config/focushud.json`:

| Параметр | По умолчанию | Описание |
| --- | :---: | --- |
| `enabled` | `true` | Включить плавное приглушение HUD |
| `alwaysDim` | `false` | Постоянно держать HUD приглушённым |
| `fadeWhenUnfocused` | `true` | Приглушать сразу при потере фокуса окна |
| `dimAlpha` | `0.4` | Видимость в приглушённом состоянии (`40%`) |
| `inactivityDelaySeconds` | `8` | Задержка до начала приглушения |
| `fadeDurationSeconds` | `2` | Длительность приглушения (`0` - мгновенно) |
| `fadeInDurationSeconds` | `0.4` | Длительность возврата (`0` - мгновенно) |
| `fadeAnimation` | `SMOOTHSTEP` | Кривая анимации |
| `countMouseClicks` | `true` | Атака, использование и выбор блока возвращают HUD |
| `countHotbarChanges` | `true` | Клавиши хотбара и колесо мыши возвращают HUD |
| `countHudKeys` | `true` | Инвентарь, выброс, смена рук, чат, команды и список игроков |
| `vanillaOnly` | `false` | Приглушать только стандартный HUD Minecraft |

## API для других модов

Клиентские моды могут вызывать `com.lyphodium.focushud.api.FocusHudApi.signalActivity()`, чтобы возвращать видимость HUD после собственной активности.

## Лицензия

All Rights Reserved (Source-Available), см. [LICENSE](LICENSE). (c) 2026 Ambar-Bochka Team.
