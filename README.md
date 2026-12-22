### <p align=right>[`→` CurseForge](https://www.curseforge.com/minecraft/mc-mods/stenographer)&ensp;[`→` Modrinth](https://modrinth.com/mod/stenographer)</p>

# Stenographer

Stenographer selects Minecraft's initial language from your system locale when creating a new game configuration.

## Why?

For many players, changing the language before they can start playing is needless setup. Stenographer handles that initial choice without taking control away afterward.

Stenographer is a lightweight, client-side mod with no runtime dependencies.

## How?

Stenographer checks the available languages only if `options.txt` has no saved language. It preserves explicit choices, including `en_us`, and keeps the English default if no language matches.

Some launchers report English with a non-English country. Stenographer retains deterministic corrections for the affected Chinese, French, German, Italian, Japanese, and Korean regions before checking Minecraft's language list.

Supports Minecraft 26.1 through 26.1.2 on Fabric and 26.1.2 on NeoForge. No Fabric API or Architectury API runtime dependency is required.

## Building

Build both platform jars with:

```sh
./gradlew build
```

Release artifacts are written to `build/libs`.

## License

**Stenographer** is licensed under the **[GNU General Public License v3.](LICENSE)**
