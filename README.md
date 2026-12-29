# MACE — Fabric client mod (Minecraft 1.21.11)

Java 21 / Fabric. Includes:
- Auto Mace Swap: selects a mace while falling; configurable delay.
- Spear Lunge helper: selects a spear; configurable helper delay. The player still performs normal spear input.
- Black/purple in-game screen, opened with Right Shift by default.
- Friend username list with add/remove and JSON persistence in `config/mace.json`.
- Per-module settings opened with right-click on module rows.

**Combat boundary:** this project does not automatically aim at or attack other players. The target-assist concept is intentionally not implemented as an automated PvP bot. The saved friend list is a management feature only in this starter UI; it is not connected to an attack-targeting system because no automated attack system is included.

## Build
1. Install a Java 21 JDK.
2. Install Gradle 8.14+ or generate a wrapper with `gradle wrapper`.
3. Run `gradle build`.
4. Find the JAR in `build/libs/`.
5. Install Fabric Loader 1.21.11 and put the JAR in `.minecraft/mods`.

## GitHub
See `GITHUB_GUIDE.md` for repository creation and push commands.

## Notes
This is source code generated for the requested target version, not a verified successful build. Fabric artifact coordinates and mappings can change; if dependency resolution fails, check Fabric's official Maven metadata and update the Gradle properties.
