# Ashes of the Domain — Dreams of Past

Recover a Domain cryosleeper or the Ark, bring it to a colony and build a Reawakening Facility. Follow the awakening in the intel screen as the colony grows and its new arrivals bring skills, equipment and blueprints.

## Installation

This update requires **Dreams of Past 3.1.0** for Starsector 0.98.5a-RC10. It replaces `jars/Cryos.jar` and keeps your existing assets and settings.

1. Close Starsector. If needed, install [the full mod by Kaysaar](https://github.com/Kaysaar/AoTD-DreamsOfPast/releases/tag/3.1.0) and its dependencies, [LazyLib 3.0+](https://github.com/LazyWizard/lazylib/releases).
2. Back up `jars/Cryos.jar` outside the mod folder.
3. Extract [AoTD-DreamsOfPast-3.1.0-xcore.1.zip](https://github.com/mordzerat/AoTD-DreamsOfPast/releases/download/v3.1.0-xcore.1/AoTD-DreamsOfPast-3.1.0-xcore.1.zip) into the folder containing this mod’s `mod_info.json`. Allow the existing JAR to be replaced.
4. Enable the mod and its dependencies in the launcher. Enable [xCORE 1.1.0](https://github.com/mordzerat/xCORE/releases/tag/v1.1.0) for background work.

If xCORE is disabled or busy, calculations run locally. To undo the update, close Starsector and put the original JAR back.

## Awakening progress

Open the cryosleeper entry in **Intel** to check progress and the estimated time remaining. With xCORE enabled, a worker forecasts the monthly change before you open the report. If colony conditions change, Intel recalculates the estimate locally. The campaign thread still applies population growth and rewards.

## Development

The [release source](https://github.com/mordzerat/AoTD-DreamsOfPast/tree/v3.1.0-xcore.1) targets Java 17. The update was built and tested with Mikohime’s JDK 28 beta, build 29. Add `xCORE.jar` to the compile classpath alongside Starsector and the mod dependencies. Keep xCORE classes out of `Cryos.jar`.

Compile the programs in `tests` separately. Run them with assertions enabled (`-ea`) both with and without xCORE on the runtime classpath.
