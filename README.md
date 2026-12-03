# Effect HUD Hider

Lightweight client-side Fabric mod for Minecraft Java 26.3.

Hides or shrinks the status effect icons at the top right of the screen. Open **Mod Menu → Effect HUD Hider → Config**:

- **Effect icons**: Shown (vanilla), Shrunk or Hidden
- **Shrunk size**: 10% to 100%, in steps of 5

Settings are saved to `config/effecthider.properties`. Needs only Fabric Loader (no Fabric API). Mod Menu is optional.

## Build

Push to GitHub. The workflow in `.github/workflows/build.yml` builds it, and the jar is under the run's **Artifacts**.
Locally: `gradle build` (Gradle 9.6, Java 25). The jar lands in `build/libs/`.
