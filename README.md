# SalimWare — Fabric 1.21.4 Client Foundation

A client-side Fabric mod foundation for Minecraft 1.21.4, Java 21. It includes a modular feature registry, an Astolfo-inspired Click GUI, typed settings, JSON configuration persistence, HUD rendering hooks, and diagnostic telemetry for controlled test environments.

## Included features

- Right Shift opens the Click GUI.
- Modular registry and categories.
- Boolean, slider, numeric, dropdown, keybind, and color settings.
- JSON configuration save/load.
- Auto Sprint, Target HUD, Elytra Helper, and Click GUI modules.
- Rotation/movement anomaly telemetry export to `config/salimware/telemetry/`.

Combat automation, anti-cheat evasion, packet delay/manipulation, and knockback modification are intentionally not included.

## Requirements

- Minecraft 1.21.4
- Fabric Loader 0.16.10 or newer
- Fabric API 0.114.0+1.21.4
- Java 21
- Gradle 8.11.1

## Build locally

```sh
gradle --no-daemon clean build
```

The output JAR is written to `build/libs/`. The included `gradlew` helper delegates to a locally installed Gradle; it is not a self-contained Gradle Wrapper because the wrapper JAR is not included.

## Build with GitHub Actions

Push this project to a GitHub repository. The workflow at `.github/workflows/build.yml` builds the mod and uploads `build/libs/*.jar` as the `SalimWare-1.21.4-JAR` artifact.
