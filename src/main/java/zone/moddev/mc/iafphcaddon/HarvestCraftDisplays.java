package zone.moddev.mc.iafphcaddon;

import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Map;

import zone.moddev.mc.skysfurniturecore.api.surface.ShelfLayout;
import zone.moddev.mc.skysfurniturecore.api.surface.SurfaceContentRegistry;
import zone.moddev.mc.skysfurniturecore.api.surface.SurfaceSetting.Category;
import zone.moddev.mc.skysfurniturecore.api.vessel.BarrelBulkStorage;
import zone.moddev.mc.iafphcaddon.food.PreparedFoodModel;

import net.minecraft.item.Item;
import net.minecraft.item.ItemFood;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.common.FMLLog;

/** Common item descriptions shared by shelves, tables, produce trays and dry-goods barrels. */
public final class HarvestCraftDisplays {
	public enum Kind {
		FRUIT(FoodShape.FRUIT, ShelfLayout.APPLE_TRAY, 128),
		PEAR(FoodShape.PEAR, ShelfLayout.APPLE_TRAY, 128),
		BERRY(FoodShape.BERRIES, ShelfLayout.PRODUCE_TRAY, 256),
		GRAPE(FoodShape.GRAPES, ShelfLayout.PRODUCE_TRAY, 128),
		BANANA(FoodShape.BANANA, ShelfLayout.CARROT_TRAY, 128),
		PINEAPPLE(FoodShape.PINEAPPLE, ShelfLayout.PRODUCE_TRAY, 128),
		MELON(FoodShape.MELON, ShelfLayout.FOOD_PAIR, 128),
		ROOT(FoodShape.ROOT, ShelfLayout.PRODUCE_TRAY, 128),
		LONG_ROOT(FoodShape.LONG_ROOT, ShelfLayout.CARROT_TRAY, 128),
		ONION(FoodShape.ONION, ShelfLayout.PRODUCE_TRAY, 128),
		LEAVES(FoodShape.LEAVES, ShelfLayout.CUTTINGS, 128),
		CABBAGE(FoodShape.CABBAGE, ShelfLayout.PRODUCE_TRAY, 128),
		BROCCOLI(FoodShape.BROCCOLI, ShelfLayout.PRODUCE_TRAY, 128),
		CORN(FoodShape.CORN, ShelfLayout.CARROT_TRAY, 128),
		MUSHROOM(FoodShape.MUSHROOM, ShelfLayout.PRODUCE_TRAY, 128),
		NUT(FoodShape.NUTS, ShelfLayout.PRODUCE_TRAY, 256),
		GRAIN(FoodShape.GRAINS, ShelfLayout.PRODUCE_TRAY, 512),
		SPICE(FoodShape.GRAINS, ShelfLayout.PRODUCE_TRAY, 256),
		FISH(FoodShape.FISH, ShelfLayout.FISH_TRAY, 128),
		MEAT(FoodShape.MEAT, ShelfLayout.MEAT_TRAY, 128),
		BREAD(FoodShape.BREAD, ShelfLayout.BREAD_ROWS, 0),
		PIE(FoodShape.PIE, ShelfLayout.FOOD_PAIR, 0),
		CAKE(FoodShape.CAKE, ShelfLayout.FOOD_PAIR, 0),
		COOKIE(FoodShape.COOKIE, ShelfLayout.COOKIE_STACKS, 0),
		BURGER(FoodShape.BURGER, ShelfLayout.FOOD_PAIR, 0),
		SANDWICH(FoodShape.SANDWICH, ShelfLayout.FOOD_PAIR, 0),
		PIZZA(FoodShape.PIZZA, ShelfLayout.CENTRED_FOOD, 0),
		BOWL(FoodShape.BOWL, ShelfLayout.FOOD_PAIR, 0),
		JAR(FoodShape.JAR, ShelfLayout.FOOD_PAIR, 0),
		DRINK(FoodShape.DRINK, ShelfLayout.FOOD_PAIR, 0),
		MEAL(FoodShape.MEAL, ShelfLayout.FOOD_PAIR, 0);

		public final FoodShape shape;
		public final ShelfLayout layout;
		public final int bulkCapacity;
		public final SurfaceContentRegistry.Descriptor descriptor;

		Kind(FoodShape shape, ShelfLayout layout, int bulkCapacity) {
			this.shape = shape;
			this.layout = layout;
			this.bulkCapacity = bulkCapacity;
			SurfaceContentRegistry.Descriptor description = new SurfaceContentRegistry.Descriptor(
				shape == FoodShape.DRINK ? Category.BOTTLE : Category.MEAL, shape.bounds).withShelfLayout(layout);
			this.descriptor = bulkCapacity > 0 ? description.withProduceTray() : description;
		}
	}

	private static final Map<String, Kind> PRODUCE = new java.util.HashMap<>();
	private static final Map<Item, Kind> ITEMS = new IdentityHashMap<>();
	private static final Map<Item, PreparedFoodModel> PREPARED = new IdentityHashMap<>();

	static {
		group(Kind.FRUIT, "apricot avocado cactusfruit cherry dragonfruit fig gooseberry grapefruit kiwi lemon lime mango olive orange papaya peach persimmon plum pomegranate starfruit tomato bellpepper chilipepper eggplant");
		group(Kind.PEAR, "pear");
		group(Kind.BERRY, "blackberry blueberry cranberry raspberry strawberry candleberry");
		group(Kind.GRAPE, "grape");
		group(Kind.BANANA, "banana");
		group(Kind.PINEAPPLE, "pineapple");
		group(Kind.MELON, "cantaloupe coconut durian wintersquash");
		group(Kind.ROOT, "beet ginger radish rutabaga sweetpotato turnip waterchestnut edibleroot");
		group(Kind.LONG_ROOT, "parsnip cucumber zucchini okra bambooshoot scallion leek celery asparagus rhubarb");
		group(Kind.ONION, "onion garlic");
		group(Kind.LEAVES, "curryleaf spiceleaf spinach seaweed tealeaf peppermint vanillabean cinnamon cotton");
		group(Kind.CABBAGE, "artichoke cabbage lettuce brusselsprout");
		group(Kind.BROCCOLI, "broccoli cauliflower");
		group(Kind.CORN, "corn");
		group(Kind.MUSHROOM, "whitemushroom");
		group(Kind.NUT, "almond cashew chestnut date nutmeg peanut pecan pistachio walnut bean peas soybean coffeebean peppercorn");
		group(Kind.GRAIN, "barley oats rice rye mustardseeds sesameseeds toastedsesameseeds sunflowerseeds");
		group(Kind.SPICE, "salt flour cornmeal cocoapowder currypowder garammasala fivespice blackpepper groundcinnamon groundnutmeg raisins honeycomb beeswax waxcomb");
		group(Kind.DRINK, "freshmilk freshwater coconutmilk soymilk bubblywater");
		group(Kind.JAR, "heavycream stock oliveoil sesameoil vinegar mayo mustard ketchup saladdressing vanilla soysauce hoisinsauce sweetandsoursauce hotsauce royaljelly");
		group(Kind.BOWL, "batter dough");
		group(Kind.MEAL, "butter pasta noodles");
		// These placeable cake items omit "cake" from their registry names.
		group(Kind.CAKE, "pavlova lamington");
	}

	private HarvestCraftDisplays() { }

	private static void group(Kind kind, String names) {
		for (String name : names.split(" ")) {
			if (PRODUCE.put(name, kind) != null) {
				throw new IllegalStateException("Duplicate HarvestCraft display: " + name);
			}
		}
	}

	/** Names are HarvestCraft registry paths, not translated names or ore-dictionary guesses. */
	public static Kind classify(String path, boolean food) {
		if (!path.endsWith("item")) {
			return path.equals("cheesecake") || path.equals("cherrycheesecake") || path.equals("pumpkincheesecake")
				|| path.equals("carrotcake") || path.equals("redvelvetcake") || path.equals("pineappleupsidedowncake")
				|| path.equals("chocolatesprinklecake") || path.equals("holidaycake")
				|| path.equals("lamingtoncake") || path.equals("pavlovacake") ? Kind.CAKE : null;
		}

		String name = path.substring(0, path.length() - 4);
		Kind produce = PRODUCE.get(name);
		if (produce != null) return produce;
		if (name.endsWith("seed") || name.endsWith("seedsseed")) return Kind.GRAIN;
		// HarvestCraft cakes include placeable ItemBlocks as well as ItemFood items.
		if (name.endsWith("cake")) return Kind.CAKE;
		if (!food) return null;
		if (name.endsWith("raw") || name.endsWith("cooked")) {
			return name.contains("mutton") || name.contains("rabbit") || name.contains("turkey")
				|| name.contains("venison") || name.contains("frog") || name.contains("turtle") ? Kind.MEAT : Kind.FISH;
		}
		if (name.endsWith("juice") || name.endsWith("smoothie") || name.endsWith("milkshake")
				|| name.endsWith("soda") || name.endsWith("tea") || name.endsWith("coffee")
				|| name.endsWith("milk") || name.endsWith("water") || name.endsWith("cider")
				|| name.equals("lemonaide") || name.equals("fruitpunch") || name.equals("eggnog")
				|| name.equals("energydrink") || name.equals("ironbrew") || name.equals("hotchocolate")
				|| name.equals("pinacolada") || name.equals("espresso") || name.equals("coffeeconleche")) return Kind.DRINK;
		if (name.endsWith("jelly") || name.endsWith("sauce") || name.endsWith("butter")
				|| name.endsWith("syrup") || name.endsWith("oil") || name.equals("mayo")
				|| name.equals("mustard") || name.equals("ketchup") || name.equals("honey")
				|| name.equals("vinegar") || name.equals("saladdressing")) return Kind.JAR;
		if (name.endsWith("soup") || name.endsWith("stew") || name.endsWith("yogurt")
				|| name.endsWith("salad") || name.endsWith("curry") || name.endsWith("oatmeal")
				|| name.endsWith("icecream") || name.equals("chili") || name.equals("rice")) return Kind.BOWL;
		if (name.endsWith("pizza")) return Kind.PIZZA;
		if (name.endsWith("pie") || name.endsWith("quiche") || name.endsWith("tart")) return Kind.PIE;
		if (name.endsWith("bread") || name.equals("damper") || name.equals("croissant")
				|| name.equals("naan") || name.endsWith("roll") || name.endsWith("bun")) return Kind.BREAD;
		if (name.endsWith("cookie") || name.endsWith("cookies") || name.endsWith("cracker")
				|| name.endsWith("crackers") || name.endsWith("biscuit") || name.equals("gingersnaps")) return Kind.COOKIE;
		if (name.endsWith("burger")) return Kind.BURGER;
		if (name.endsWith("sandwich") || name.equals("pbandj") || name.equals("blt")
				|| name.equals("grilledcheese")) return Kind.SANDWICH;
		return Kind.MEAL;
	}

	static void register() {
		int bulk = 0;
		for (Item item : Item.REGISTRY) {
			ResourceLocation id = item.getRegistryName();
			if (id == null || !id.getResourceDomain().equals("harvestcraft")) continue;
			Kind kind = classify(id.getResourcePath(), item instanceof ItemFood);
			if (kind == null) continue;

			ITEMS.put(item, kind);
			PreparedFoodModel model = PreparedFoodModel.create(id.getResourcePath(), kind);
			if (model != null) PREPARED.put(item, model);
			SurfaceContentRegistry.register(item, stack -> model == null ? kind.descriptor : model.descriptor);
			if (kind.bulkCapacity > 0) {
				if (kind == Kind.GRAIN) {
					int colour = id.getResourcePath().equals("riceitem") ? 0xE5D8B8 : 0xC7A36B;
					BarrelBulkStorage.registerGranularItem(item, kind.bulkCapacity, colour);
				} else {
					BarrelBulkStorage.registerItem(item, kind.bulkCapacity);
				}
				bulk++;
			}
		}

		FMLLog.info("[iafphcaddon] Registered %s food/ingredient displays; %s dry goods for trays and barrels", ITEMS.size(), bulk);
	}

	public static Map<Item, Kind> all() {
		return Collections.unmodifiableMap(ITEMS);
	}

	public static PreparedFoodModel preparedModel(Item item) {
		return PREPARED.get(item);
	}
}
