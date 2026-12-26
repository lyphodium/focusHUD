# Changelog

## 1.2.0 - 2026-12-25

Multi-loader release adding **NeoForge**, **Forge / legacy NeoForge `1.20.1`**, and **Quilt Loader** compatibility alongside all 8 Fabric targets.

### Added

- NeoForge builds for 7 Minecraft targets: `1.21.1`, `1.21.4`, `1.21.11`, `26.1`-`26.1.2`, `26.2`, `26.3`, `26.4`, and `26.4.1`, with optional YACL `IConfigScreenFactory` integration and `vanillaOnly` layer tracking (`RenderGuiLayerEvent` / `RenderHudLayerEvent`).
- Forge / legacy NeoForge `1.20.1` build (`focushud-1.2.0+mc1.20.1-forge.jar`, Forge `[47.1,)`) with SRG refmap, `ForgeGui` event tracking, and optional YACL `ConfigScreenHandler` integration.
- Platform helper (`FocusHudPlatform`) abstracting config directory and mod-loaded checks across Fabric, Quilt, NeoForge, and Forge.

### Changed

- Lowered `fabricloader` requirement on `26.x` Fabric JARs from `>=0.20.1` to `>=0.19.0` so Quilt Loader `0.30.2+` (which exposes `fabricloader 0.19.5`) loads them cleanly without extra shims.
- Updated `custom.modmenu.links` in `fabric.mod.json` with direct Modrinth and CurseForge project links.
- Updated NeoForge `26.4` metadata to use `iconFile` and removed deprecated `LoadingModList.get()` usage.

### Fixed

- Added `moddedPassDepth` / `moddedDepth` tracking in `HudRenderState` and `LegacyHudShaderState` so `vanillaOnly` accurately isolates vanilla layers on NeoForge and Forge and prevents `vanillaDepth` leaks around custom overlays.
- Hooked Forge `1.20.1` HUD frame boundaries via `RenderGuiEvent.Pre/Post` and `RenderGuiOverlayEvent.Pre/Post` because `ForgeGui.render` overrides `Gui.render` without calling `super`.
- Tracked `"minecraft"` namespace layers directly via `NeoForgeLayerTracker` on NeoForge `1.21.1`-`26.4` because NeoForge splits vanilla HUD elements into individual layers.
- Fixed `collectReleases` to depend on Forge `reobfJar` so the packaged `1.20.1` Forge JAR always contains SRG-reobfuscated bytecode.

## 1.1.0 - 2026-12-25

Multi-version Fabric release covering Minecraft `1.20.1`, `1.21.1`, `1.21.4`, `1.21.11`, `26.1`-`26.1.2`, `26.2`, `26.3`, `26.4`, and `26.4.1`.

### Added

- Multi-version Gradle setup producing release artifacts for 8 Fabric targets (`mc1.20.1`, `mc1.21.1`, `mc1.21.4`, `mc1.21.11`, `mc26.1`, `mc26.2`, `mc26.3`, `mc26.4`).
- Animated `.webp` option previews in the YACL settings screen.
- Single-page YACL layout with grouped options and a collapsed Compatibility section.
- Hand-drawn `32x32` pixel-art icon (`hud_emerald`) and README banner.
- Bilingual `README.md`, `README.ru.md`, `docs/MODRINTH.md`, and `docs/CURSEFORGE.md` with GIF showcase and EN/RU settings screenshots.
- Bundled JSON translation loader (`FocusHudLang`) so UI text works without Fabric API.
- Optional Mod Menu mixin plugin (`FocusHudMixinPlugin`), `custom.modmenu.links`, and author header integration.

### Changed

- Removed required runtime dependencies on Fabric API, Mod Menu, and YACL; only Fabric Loader, the matching Java runtime, and Minecraft are required.
- Updated default `dimAlpha` to `0.4` (`40%`).
- Updated toolchain to Gradle 9.9.4, Fabric Loom 1.20.2, Fabric Loader 0.20.1, Mod Menu 22.0.0-rc.3 (26.4), and YACL 3.9.12 (26.x) / 3.8.1 (1.21.x) / 3.6.6 (1.20.1).
- Updated license to `All Rights Reserved (Source-Available)` for Ambar-Bochka Team.
- Optimized extraction and render hot paths in `HudRenderState`, `HudAlphaUtil`, `HudFadeController`, and `InputActivityTracker`.
- Changed release archive naming to `focushud-1.1.0+mc<target>.jar`.

### Fixed

- Captured discrete mouse clicks and key taps shorter than a single client tick via `KeyMappingMixin`.
- Prevented backup filename collisions when quarantining multiple malformed config files within the same millisecond.

## 1.0.1 - 2026-07-13

### Added

- A public, thread-safe `FocusHudApi.signalActivity()` contract for companion HUD mods.
- Activity-sequence consumption in the fade controller, allowing Immersive HUD to wake focusHUD after configured gameplay events.

Existing behavior is unchanged when no companion mod sends an attention signal.

## 1.0.0 - 2026-07-10

First stable release for Minecraft 26.2.

### Added

- A four-tab YACL configuration experience with grouped options, contextual help, dependent-state disabling, and complete English and Russian text.
- Separate fade-in and fade-out timing, easing choices, opacity controls, focus behavior, always-dim mode, and configurable activity triggers.
- Vanilla-only compatibility mode for setups with independently rendered mod overlays.
- Automated release-resource validation for metadata, translations, the mod icon, and mixin configuration.
- Reproducible release artifacts.

### Changed

- Pinned the release toolchain to Java 25, Fabric Loader 0.19.3, Fabric API 0.154.2+26.2, Mod Menu 20.0.1, YACL 3.9.5+26.2-fabric, Fabric Loom 1.17.13, and Gradle 9.6.1.
- Replaced the floating Loom snapshot and beta Mod Menu dependency with stable releases.
- Made archive ordering and timestamps reproducible and added release manifest metadata for lyphodium.
- Declared Mod Menu and YACL as required runtime dependencies.

### Fixed

- Replaced YACL's missing reset glyph with a crisp pixel icon and preserved active/disabled button states.
- Made Cancel and Undo safe by editing a draft config; failed saves stay retryable instead of silently clearing pending changes.
- Added atomic config writes, field-level validation, legacy alpha migration, canonical repair, and quarantine for malformed JSON.
- Removed double alpha application from delegated GUI constructors and corrected premultiplied item and picture-in-picture colors.
- Isolated HUD render state per thread and made nested vanilla passes safe around third-party injections.
- Sampled transitions on render frames for smooth motion and hardened duration/opacity calculations against overflow and non-finite values.
- Kept `runClient` reliable after `clean` by excluding Loom's generated dev-launch argument files from the configuration cache.
- Preserved escaped newlines when expanding release metadata so the packaged `fabric.mod.json` remains strict JSON.

### Compatibility

- Targets Minecraft 26.2 exactly and runs on the Fabric client environment only.
- Requires Java 25; server installation is neither required nor supported.
