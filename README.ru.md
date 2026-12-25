<div align="center">

<img src="docs/title.png" width="520" alt="focusHUD" />

**Плавное автоматическое приглушение HUD для Minecraft Fabric**

[English](README.md) | [Русский](README.ru.md)

![Fabric](https://img.shields.io/badge/loader-Fabric-dbd0b4?style=flat-square)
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
- Настройки через опциональные **Mod Menu** + **YetAnotherConfigLib (YACL)** с анимированными превью
- Русский и английский языки

## Скачать

| Minecraft | Файл | Java |
| --- | --- | :---: |
| `26.4`, `26.4.1` | `focushud-1.1.0+mc26.4.jar` | 25 |
| `26.3` | `focushud-1.1.0+mc26.3.jar` | 25 |
| `26.2` | `focushud-1.1.0+mc26.2.jar` | 25 |
| `26.1` - `26.1.2` | `focushud-1.1.0+mc26.1.jar` | 25 |
| `1.21.11` | `focushud-1.1.0+mc1.21.11.jar` | 21 |
| `1.21.4` | `focushud-1.1.0+mc1.21.4.jar` | 21 |
| `1.21.1` | `focushud-1.1.0+mc1.21.1.jar` | 21 |
| `1.20.1` | `focushud-1.1.0+mc1.20.1.jar` | 17 |

Обязательных зависимостей кроме Fabric Loader нет. Mod Menu и YACL опциональны.

## Настройки

Открываются в **Mod Menu -> focusHUD -> Configure** либо в файле `config/focushud.json`:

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
