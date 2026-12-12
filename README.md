# Boneless Horse

A NeoForge mod for Minecraft 1.21.1 that lets you remove the bones from horses.

## Features

- Shear adult horses to turn them into liquid horse and collect their bones.
- Collect liquid horse in a bucket.
- Craft a horse spawn egg using eight bones around a liquid horse bucket.
- Craft Horse Boots with bones and a liquid horse bucket for improved movement and a chargeable horse-style jump with its own HUD.
- Cook horse eggs on a campfire to get glue, used for glue boots or to make and use the glue gun which stops enemies from moving.

## Building

Requires JDK 21. The Gradle wrapper is included.

```sh
bash ./gradlew build
```

The mod JAR is written to `build/libs/`. On Windows, use `gradlew.bat build`.

## Development

```sh
bash ./gradlew runClient
bash ./gradlew runServer
bash ./gradlew runData
```

The project targets NeoForge 21.1.268. Versions and mod metadata are configured in `gradle.properties`.

Generated recipes and item models in `src/generated/resources` are included in version control. Run `runData` after changing their generators. Editable `.pxo` artwork is retained alongside the textures but excluded from the built JAR.

Local IDE files, Gradle caches, build outputs, and the `run/` game directory are ignored by Git.

## License

Boneless Horse is licensed under the [MIT License](LICENSE). The original NeoForged MDK template files retain their MIT license notice in [TEMPLATE_LICENSE.txt](TEMPLATE_LICENSE.txt).
