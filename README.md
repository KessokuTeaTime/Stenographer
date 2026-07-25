### <p align=right>[`→` CurseForge](https://www.curseforge.com/minecraft/mc-mods/stenographer)&ensp;[`→` Modrinth](https://modrinth.com/mod/stenographer)</p>

# Stenographer

Stenographer selects Minecraft's language from your system locale when the game is still using its default English setting.

## Why?

For many players, it is just a waste of time to change the game language to their locales every time they launch Minecraft, as modifying the game options file is quite a hassle.

Stenographer is a lightweight, client-side mod with a single behavior mixin.

## How?

Stenographer changes the language only when Minecraft is set to `en_us` and the normalized system locale differs. Existing language choices are never overwritten.

Some launchers report English with a non-English country. For the country codes supported by Java's predefined locales, Stenographer repairs that mismatch deterministically.

Supports Minecraft 26.1 through 26.1.2 on Fabric and NeoForge. No Fabric API or Architectury API runtime dependency is required.

## Building

Build both platform jars with:

```sh
./gradlew build
```

Release artifacts are written to `build/libs`.

## License

**Stenographer** is licensed under the **[GNU General Public License v3.](LICENSE)**
