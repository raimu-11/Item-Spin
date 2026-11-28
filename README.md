# ItemSpin (prototype)

Fabric client mod project targeting Minecraft Java 1.21.8.

## Current prototype
- G is registered as the spin key (rebindable in Options → Controls).
- A quick tap starts one complete spin.
- Holding G keeps the held item rotating; releasing after a longer hold stops it.
- The renderer hook targets first-person held-item rendering, so it applies to any non-empty held item.
- This safe prototype keeps all vanilla item textures and models unchanged. Sword/knife redesigns and weapon-like custom models are not included.

## Build
Requires JDK 21 and Gradle 8.12 or newer with internet access for the first dependency download.

From this folder run:

```bash
gradle build
```

The remapped mod jar should be created in `build/libs/` (look for `itemspin-0.1.0.jar`).

## Install
Copy the built jar into the Minecraft instance's `mods` folder together with Fabric API for Minecraft 1.21.8.

## Notes
This is an initial source prototype and has not been compiled or tested in a Minecraft runtime in this environment. The exact rotation axis/speed may need adjustment after an in-game test.
