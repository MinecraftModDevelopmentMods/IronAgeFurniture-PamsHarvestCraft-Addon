# Iron Age Furniture: Pam's HarvestCraft Add-on

Display HarvestCraft food and drinks on Iron Age Furniture, stock produce trays and fill barrels with dry goods.
With Iron Age Brewing installed, you can also use HarvestCraft ingredients in the foudre.

See the [player wiki](https://github.com/MinecraftModDevelopmentMods/IronAgeFurniture-PamsHarvestCraft-Addon/wiki)
for crafting patterns, storage capacities and the brewing cookbook.

## Installation

For Minecraft 1.10.2 with Forge, install the add-on and these three mods on both the client and the server.

- [Skys Furniture Core](https://www.curseforge.com/minecraft/mc-mods/skysfurniturecore/files/10394577) `0.1.0.110021`
- [Iron Age Furniture](https://www.curseforge.com/minecraft/mc-mods/ironagefurniture/files/10411113) `0.5.x.110021`
- [Pam's HarvestCraft](https://www.curseforge.com/minecraft/mc-mods/pams-harvestcraft/files/2428363) `1.10.2j`

[Iron Age Brewing](https://www.curseforge.com/minecraft/mc-mods/ironagebrewing/files/10415730) is optional.
Use Brewing `0.1.1.110021` with Furniture `0.5.1.110021`. The original Brewing `0.1.0.110021` requires Furniture `0.5.0.110021`.

## Building from source

Run `gradlew clean verifyReleaseCandidate` with Java 17. The wrapper builds Java 8 JARs in `build/libs`,
runs the tests and checks the packaged mod. Install the JAR without a `-sources` or `-javadoc` suffix.

The build downloads Furniture `0.5.1.110021` and Core `0.1.0.110021` from MMD Maven, and Brewing
`0.1.1.110021` and HarvestCraft `1.10.2j` from Curse Maven. It checks each file against the SHA-256
in `gradle.properties`. All four dependencies stay separate from the add-on.

For joint development, build the three sibling projects' development JARs first and run
`gradlew build -PuseSiblingJars=true`. To override individual locations, use `-PiafDeobfJar=<path>`,
`-PfurnitureCoreDeobfJar=<path>` or `-PiabDeobfJar=<path>`. Release verification rejects those overrides.
`-PharvestCraftJar=<path>` can supply a local copy of the exact HarvestCraft file.

## Furniture displays

The addon describes HarvestCraft's food registry without depending on HarvestCraft Java classes. Raw fruit, vegetables,
nuts, seeds, grains and selected dry ingredients share the shelf layouts with portable produce trays. Shelves and trays
accept one item per click and keep each batch's exact item data. Closed fluid barrels remain unchanged; putting eligible
dry goods into an empty upright barrel opens it for bulk storage. Capacities are 128 for larger produce and raw fish/meat,
256 for berries, nuts and dry ingredients, and 512 for grain and planting seeds. A barrel holds one matching batch.
Seeds and grain use a continuous granular barrel fill that rises with the stored amount, with small kernels resting on
the fill. They do not use the widely spaced layers intended for whole vegetables. Rice uses a pale grain colour.

Shelf quantities follow the model: nine round fruits, six portions of roots/berries/nuts/grain, fifteen slender vegetables
or leafy cuttings, three fish, two meat portions, five loaves, six cookies or donuts, six muffins, four small pastries, or two
ordinary meals, pies, whole cakes and jars. Pizza and large roast platters occupy one place. Whole large fruit uses two
places. Drinks retain the eight-place bottle shelf and its picker, including existing apple/grape juice saves.
Prepared meals and drinks do not go into produce trays or dry-goods barrels.

Pastry folds, crusts, cake layers, frosting, noodles, meat, vegetables and fillings are modelled in 3D. Item icons
are never pasted onto food surfaces. Raw produce can use runtime sprite colours; no HarvestCraft textures or source are
shipped in the addon. Geometry is cached per item and supplies the interaction bounds, with opaque and glass parts batched
separately. Ordinary inventory icons and HarvestCraft recipes are unchanged.

HarvestCraft's placeable cake items are registered alongside its food-item cake forms. Both use the same two-place whole
cake layout. Previously stocked rows are kept visible and retrievable when a refined display lowers the new-item capacity;
they do not lose their contents on reload, and refill follows the new limit.
Pavlova and lamington use that layout too, even though their item registry names omit "cake".
Cooking ingredients that HarvestCraft registers as ordinary items, such as butter, pasta, sauces and bubbly water, also
receive shaped displays rather than falling back to flat item icons.

From the IAF checkout, run `gradlew preparePhase5Eclipse` and select `Phase5-furniture-harvestcraft-client` to test without
Brewing, or `Phase5-furniture-brewing-harvestcraft-client` to include Brewing. The corresponding server profiles are isolated.
The automated fixture writes `harvestcraft-display-audit.tsv` with every covered item, layout and capacity, and captures
thirteen shelf galleries, a whole-cake table preview, and filled produce racks and barrels in a disposable world.
