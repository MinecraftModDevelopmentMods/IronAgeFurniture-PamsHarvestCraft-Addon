package zone.moddev.mc.iafphcaddon.food;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import zone.moddev.mc.iafphcaddon.FoodShape.Box;
import zone.moddev.mc.iafphcaddon.HarvestCraftDisplays.Kind;
import zone.moddev.mc.skysfurniturecore.api.surface.ShelfLayout;
import zone.moddev.mc.skysfurniturecore.api.surface.SurfaceContentRegistry;
import zone.moddev.mc.skysfurniturecore.api.surface.SurfaceSetting.Category;

import net.minecraft.util.math.AxisAlignedBB;

/** Cached common-side geometry supplies both rendering and the exact surface placement bounds. */
public final class PreparedFoodModel extends FoodModelBuilder {
	public final List<Box> geometry;
	public final SurfaceContentRegistry.Descriptor descriptor;

	private PreparedFoodModel(List<Box> boxes, ShelfLayout layout, Category category) {
		super(boxes);
		double x1 = Double.POSITIVE_INFINITY, y1 = x1, z1 = x1;
		double x2 = Double.NEGATIVE_INFINITY, y2 = x2, z2 = x2;
		for (Box box : boxes) {
			x1 = Math.min(x1, box.x1); y1 = Math.min(y1, box.y1); z1 = Math.min(z1, box.z1);
			x2 = Math.max(x2, box.x2); y2 = Math.max(y2, box.y2); z2 = Math.max(z2, box.z2);
		}

		List<Box> grounded = new ArrayList<>();
		for (Box box : boxes) {
			grounded.add(new Box(box.x1, box.y1 - y1, box.z1, box.x2, box.y2 - y1, box.z2, box.colour, box.alpha));
		}
		this.geometry = Collections.unmodifiableList(grounded);
		this.descriptor = new SurfaceContentRegistry.Descriptor(category,
			new AxisAlignedBB(x1 / 16, 0, z1 / 16, x2 / 16, (y2 - y1) / 16, z2 / 16)).withShelfLayout(layout);
	}

	public static PreparedFoodModel create(String path, Kind kind) {
		if (kind.bulkCapacity > 0 || kind == Kind.COOKIE) return null;
		String name = path.endsWith("item") ? path : path + "item";
		// Whole loaves retain the established five-loaf arrangement.
		if (kind == Kind.BREAD && name.endsWith("breaditem")
				&& !containsAny(name, "fairybread", "garlicbread", "toast")) return null;

		List<Box> boxes = new ArrayList<>();
		ShelfLayout layout = ShelfLayout.FOOD_PAIR;
		Category category = kind == Kind.DRINK ? Category.BOTTLE : Category.MEAL;
		BakedFoodModels baked = new BakedFoodModels(boxes);
		ContainerFoodModels containers = new ContainerFoodModels(boxes);
		IngredientFoodModels ingredients = new IngredientFoodModels(boxes);

		if (name.equals("boiledeggitem")) {
			ingredients.egg();
			layout = ShelfLayout.SMALL_FOOD_ROWS;
		} else if (name.equals("cheeseitem")) {
			ingredients.cheese();
			layout = ShelfLayout.SMALL_FOOD_ROWS;
		} else if (name.equals("butteritem")) {
			ingredients.butter();
			layout = ShelfLayout.FOOD_FOUR;
		} else if (name.equals("firmtofuitem") || name.equals("silkentofuitem") || name.startsWith("rawtof")) {
			ingredients.tofu(name);
			layout = ShelfLayout.SMALL_FOOD_ROWS;
		} else if (name.equals("picklesitem") || name.equals("gherkinitem")) {
			ingredients.pickle();
			layout = ShelfLayout.CARROT_TRAY;
		} else if (name.equals("chocolatecherryitem") || name.equals("chocolatestrawberryitem")) {
			ingredients.chocolateFruit(name);
			layout = ShelfLayout.SMALL_FOOD_ROWS;
		} else if (name.equals("cottoncandyitem")) {
			ingredients.cottonCandy();
			layout = ShelfLayout.FOOD_FOUR;
		} else if (name.equals("scrambledeggitem")) {
			ingredients.scrambledEggs();
		} else if (containsAny(name, "caramelitem", "chutneyitem", "nutellaitem", "vegemiteitem")) {
			containers.renderHarvestCraftJar(name);
		} else if (containsAny(name, "chilichocolate", "chocolatecaramelfudge", "chocovoxels", "marzipan", "turkishdelight")) {
			baked.renderSquareSweetPlateFood(name);
			layout = ShelfLayout.SMALL_FOOD_ROWS;
		} else if (containsAny(name, "candiedwalnuts", "saltedsunflowerseeds")) {
			containers.renderHarvestCraftSnackBowl(name);
			layout = ShelfLayout.FOOD_FOUR;
		} else if (containsAny(name, "beansandrice", "broccolindip", "coconutcream", "coleslaw", "creamedcorn",
				"custard", "dhalitem", "extremechili", "friedrice", "gravyitem", "guacamole", "hummus", "kimchi",
				"museli", "mushroomrisotto", "refriedbeans", "salsaitem", "vindaloo")) {
			containers.renderHarvestCraftBowl(name);
		} else if (kind == Kind.CAKE && !name.equals("ricecakeitem")) {
			baked.wholeCake(name);
		} else if (containsAny(name, "muffin", "cupcake")) {
			baked.singleMuffin(name);
			layout = ShelfLayout.SMALL_FOOD_ROWS;
		} else if (containsAny(name, "donut")) {
			baked.renderDonutPlateFood(name);
			layout = ShelfLayout.COOKIE_STACKS;
		} else if (name.contains("pretzel")) {
			baked.singlePretzel(name);
			layout = ShelfLayout.FOOD_FOUR;
		} else if (containsAny(name, "croissant", "pretzel", "brownie", "baklava", "shortbread", "mochi", "manjuu")
				|| name.equals("ricecakeitem") || name.endsWith("bunitem")
				|| containsAny(name, "cinnamonroll", "jamroll", "chocolateroll")) {
			baked.renderBakedPlateFood(name);
			layout = ShelfLayout.FOOD_FOUR;
		} else if (kind == Kind.DRINK) {
			containers.renderHarvestCraftDrink(name);
		} else if (kind == Kind.JAR) {
			containers.renderHarvestCraftJar(name);
		} else if (kind == Kind.BOWL) {
			containers.renderHarvestCraftBowl(name);
		} else if (containsAny(name, "jellybeans", "gummy", "popcorn", "trailmix", "marshmellow", "cornflakes", "taffy", "pralines")) {
			containers.renderHarvestCraftSnackBowl(name);
			layout = ShelfLayout.FOOD_FOUR;
		} else {
			new MealFoodModels(boxes).renderHarvestCraftPlate(name);
			if (kind == Kind.PIZZA || containsAny(name, "sundayroast", "roastchicken", "potroast", "delightedmeal", "homestylelunch")) {
				layout = ShelfLayout.CENTRED_FOOD;
			}
		}

		return new PreparedFoodModel(boxes, layout, category);
	}
}
