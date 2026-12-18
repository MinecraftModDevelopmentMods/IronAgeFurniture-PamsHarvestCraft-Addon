# Iron Age Furniture: Pam's HarvestCraft Add-on

This Minecraft 1.10.2 add-on requires Pam's HarvestCraft and any Iron Age Furniture
`0.5.x.110021` release. Food displays work without Iron Age Brewing. If Brewing
is installed, the add-on also registers ingredients and recipes before Brewing
finalises its catalogue. No HarvestCraft classes, models or artwork are redistributed.

Build with Java 17 and the checked-in Gradle wrapper; output classes target
Java 8. Build the IAF110 and IAB110 development JARs first. The build reads
each checkout's version from its own `gradle.properties` file.
`-PiafDeobfJar=<path>` and `-PiabDeobfJar=<path>` override those locations.
It verifies HarvestCraft 1.10.2j (CurseForge project 221857, file 2428363)
as a fixture; `-PharvestCraftJar=<path>` accepts the same verified bytes.
No dependency is bundled. The optional IAB bridge is loaded only when IAB
is present.

Run `gradlew check build javadoc auditArtifacts` to produce and audit the
runtime, sources and Javadoc JARs. No CurseForge project ID, release or
public artwork is assigned to this candidate.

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

The prepared-food geometry from the v1.0 donor is split into baked foods, plated meals, containers, pantry ingredients and shared cuboid/colour
helpers. Pastry folds, crusts, cake layers, frosting, noodles, meat, vegetables and fillings are modelled in 3D. Item icons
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
