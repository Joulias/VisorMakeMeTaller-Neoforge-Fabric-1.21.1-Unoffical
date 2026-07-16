# VisorMakeMeTaller Neoforge 1.21.1 Unoffical

**Author:** Joulias

This is the unofficial NeoForge 1.21.1 version of VisorMakeMeTaller.

VisorMakeMeTaller is an addon that allows you to change your height in the game.

To change your height go into VR Settings then Setup Addons and you should be able to adjust your height there. You can choose anywhere from 3ft-7ft or pick the Minecraft option which would set you to the proper height of the Minecraft player model.

This addon should help improve the experience by not making you feel so "small" in the world of Minecraft. This helps greatly for those who want to play while sitting down.

Note:
This addon was made for Visor 0.4.0 I am unsure if it will work on earlier versions or newer ones when they release.

## Compatibility

- Minecraft 1.21.1
- NeoForge 21.1.234 or newer
- The unofficial NeoForge port of Visor 0.4.0 or newer
- Java 21

## Building

The NeoForge port of Visor is not an official Visor release, so its JAR is not bundled in this repository. Build Visor for NeoForge first, then either place its JAR at `libs/Visor-0.4.0-NeoForge-1.21.1.jar` or provide its location when building.

PowerShell:

```powershell
$env:VISOR_NEOFORGE_JAR = 'C:\path\to\Visor-0.4.0-NeoForge-1.21.1.jar'
.\gradlew.bat clean build
```

Command line property:

```powershell
.\gradlew.bat clean build -Plocal_visor_jar='C:\path\to\Visor-0.4.0-NeoForge-1.21.1.jar'
```

The finished addon JAR is created in `mod-forge/build/libs`. Use the JAR without the `dev-shadow` or `sources` classifier.
