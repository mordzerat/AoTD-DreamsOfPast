# Ashes of the Domain — Dreams of Past

**Unofficial fork** maintained by [mordzerat](https://github.com/mordzerat/AoTD-DreamsOfPast). Original mod by [Kaysaar](https://github.com/Kaysaar/AoTD-DreamsOfPast).

Recover a cryosleeper or the Ark and awaken its passengers at a colony. Track their progress and rewards in Intel.

[Download 3.1.2](https://github.com/mordzerat/AoTD-DreamsOfPast/releases/tag/v3.1.2) · [SHA-256](https://github.com/mordzerat/AoTD-DreamsOfPast/releases/download/v3.1.2/SHA256SUMS.txt) · Starsector 0.98.5a-RC10

## Installation

1. Close Starsector and move any previous copy of Dreams of Past out of `mods`.
2. Extract [Ashes.of.The.Domain.-.Dreams.of.Past.zip](https://github.com/mordzerat/AoTD-DreamsOfPast/releases/download/v3.1.2/Ashes.of.The.Domain.-.Dreams.of.Past.zip) into `mods`. Check that `mod_info.json` and `jars/Cryos.jar` are inside the same mod folder.
3. Install [LazyLib 3.0+](https://github.com/LazyWizard/lazylib/releases). Enable the mod and its dependencies in the launcher.

To use additional CPU cores, enable [xCORE](https://github.com/mordzerat/xCORE/releases/latest) 2.2.6 or newer (requires Java 28). Calculations run locally when xCORE is unavailable.

## Features

### Awakening progress

Open the cryosleeper entry in **Intel** to check progress and the estimated time remaining. With xCORE enabled, a worker forecasts the monthly change before you open the report. If colony conditions change, Intel recalculates the estimate locally. The campaign thread still applies population growth and rewards.

## Verification

Run `python tools/verify.py` with Python 3.9 or later to check the manifest, version links and runtime JAR. To check a release, download the ZIP and `SHA256SUMS.txt` into the same folder and pass the ZIP path as the final argument.

## Development

The release was compiled with Mikohime’s JDK 28 beta, build 29, targeting Java 17.

Add Starsector, the mod dependencies and `xCORE.jar` to the compile classpath. Keep xCORE classes out of the mod JAR.

Compile the standalone programs in `tests` separately. Run them with assertions enabled (`-ea`) both with and without xCORE. The optional Hands of Demiurge integration requires its API at compile time.

Work on `main` in [this fork](https://github.com/mordzerat/AoTD-DreamsOfPast). Keep upstream read-only. Never submit pull requests to the original AoTD repositories or companion libraries.
