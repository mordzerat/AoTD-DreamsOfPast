# Ashes of the Domain — Dreams of Past

Recover a Domain cryosleeper or the Ark, bring it to a colony and build a Reawakening Facility. Follow the awakening in the intel screen as the colony grows and its new arrivals bring skills, equipment and blueprints.

## Installation

1. Install [LazyLib](https://github.com/LazyWizard/lazylib) 3.0 or later.
2. Extract the [Dreams of Past release](https://github.com/Kaysaar/AoTD-DreamsOfPast/releases) into Starsector’s `mods` directory. The mod folder should contain `mod_info.json` and `jars/Cryos.jar`.
3. Enable both mods in the launcher.

## Optional background forecasts

On Starsector 0.98.5a-RC10, builds with [xCORE](https://github.com/mordzerat/xCORE) support can use xCORE 1.1.0 to project monthly awakening progress and time remaining. Enable xCORE in the launcher to use it. If a forecast is unavailable or the colony changes, the mod calculates the current estimate locally. Colony growth and rewards stay on the campaign thread.

For development, add `xCORE.jar` to the Java 17 compile classpath alongside the Starsector and mod libraries. Keep it out of `Cryos.jar`.
