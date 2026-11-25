package zone.moddev.mc.iafphcaddon.food;

import java.util.List;

import zone.moddev.mc.iafphcaddon.FoodShape.Box;

/** Shared cuboid capture and ingredient colours for the donor food geometry. */
class FoodModelBuilder {
	protected final List<Box> boxes;

	FoodModelBuilder(List<Box> boxes) {
		this.boxes = boxes;
	}

	protected void drawCuboid(double x1, double y1, double z1, double x2, double y2, double z2, float[] colour) {
		drawCuboid(x1, y1, z1, x2, y2, z2, colour[0], colour[1], colour[2], 1);
	}

	protected void drawCuboid(double x1, double y1, double z1, double x2, double y2, double z2, float r, float g, float b) {
		drawCuboid(x1, y1, z1, x2, y2, z2, r, g, b, 1);
	}

	protected void drawCuboid(double x1, double y1, double z1, double x2, double y2, double z2, float r, float g, float b, float alpha) {
		int colour = (channel(r) << 16) | (channel(g) << 8) | channel(b);
		this.boxes.add(new Box(x1 * 16, y1 * 16, z1 * 16, x2 * 16, y2 * 16, z2 * 16, colour, alpha));
	}

	private static int channel(float value) {
		return Math.max(0, Math.min(255, Math.round(value * 255)));
	}

	protected static float[] getSweetAccentColor(String name, float[] base) {
		if (containsAny(name, "chocolate", "brownie", "timtam", "cinnamon")) {
			return new float[] {0.27F, 0.12F, 0.045F};
		}
		if (containsAny(name, "strawberry", "raspberry", "cherry", "jam")) {
			return new float[] {0.72F, 0.075F, 0.085F};
		}
		if (containsAny(name, "blueberry", "blackberry", "grape", "fig")) {
			return new float[] {0.29F, 0.12F, 0.45F};
		}
		if (containsAny(name, "honey", "caramel", "maple", "nut", "baklava")) {
			return new float[] {0.77F, 0.48F, 0.15F};
		}
		return brighten(base, 1.15F);
	}

	protected static boolean isBottleIngredientName(String itemName) {
		return itemName.endsWith("syrupitem")
			|| equalsAny(itemName, "oliveoilitem", "sesameoilitem", "vinegaritem", "soysauceitem",
				"hotsauceitem", "hoisinsauceitem", "saladdressingitem", "sweetandsoursauceitem");
	}

	protected static boolean isBottleDrinkShapeName(String itemName) {
		return containsAny(itemName, "soda", "cola", "rootbeer", "cider")
			|| isBottleIngredientName(itemName);
	}

	protected static boolean isPotatoPlateFoodName(String itemName) {
		return containsAny(itemName, "bakedsweetpotato", "loadedbakedpotato", "scallionbakedpotato",
			"butteredpotato", "tunapotato", "roastpotatoes", "candiedsweetpotatoes",
			"mashedpotatoes", "garlicmashedpotatoes", "mashedsweetpotatoes", "potatocakes",
			"potatoandcheesepirogi", "poutine", "sweetpotatosouffle", "bakedturnips");
	}

	protected static boolean containsAny(String itemName, String... values) {
		for (String value : values) {
			if (itemName.contains(value)) {
				return true;
			}
		}

		return false;
	}

	protected static boolean equalsAny(String itemName, String... values) {
		for (String value : values) {
			if (itemName.equals(value)) {
				return true;
			}
		}

		return false;
	}

	protected static boolean isCreamDessertBowlName(String itemName) {
		return containsAny(itemName, "yogurt", "icecream", "custard")
			|| equalsAny(itemName, "coconutcreamitem", "heavycreamitem");
	}

	protected static float[] getCreamDessertAccentColor(String itemName) {
		if (containsAny(itemName, "plain", "vanilla", "coconut", "creamitem", "heavycream")) {
			return new float[] { 0.92F, 0.78F, 0.42F };
		}

		return inferFoodColor(itemName);
	}

	protected void renderPlateBase() {
		float[] ceramic = new float[] { 0.86F, 0.84F, 0.78F };
		float[] rim = darken(ceramic, 0.78F);
		float[] shadow = darken(ceramic, 0.48F);

		drawCuboid(-0.245D, 0.000D, -0.175D, 0.245D, 0.018D, 0.175D, shadow[0], shadow[1],
			shadow[2]);
		drawCuboid(-0.225D, 0.018D, -0.155D, 0.225D, 0.043D, 0.155D, ceramic[0], ceramic[1],
			ceramic[2]);
		drawCuboid(-0.265D, 0.043D, -0.188D, 0.265D, 0.062D, 0.188D, rim[0], rim[1], rim[2]);
	}

	protected static float[] getPieFillingColor(String itemName) {
		if (itemName.contains("applepie")) {
			return new float[] {0.86F, 0.70F, 0.36F};
		}

		if (itemName.contains("gooseberry")) {
			return new float[] {0.50F, 0.61F, 0.18F};
		}

		if (containsAny(itemName, "keylime", "spinach")) {
			return new float[] { 0.34F, 0.58F, 0.18F };
		}

		if (containsAny(itemName, "pumpkin", "sweetpotato")) {
			return new float[] { 0.86F, 0.42F, 0.10F };
		}

		if (containsAny(itemName, "cherry", "strawberry", "raspberry")) {
			return new float[] { 0.72F, 0.08F, 0.08F };
		}

		if (containsAny(itemName, "blueberry", "blackberry", "gooseberry")) {
			return new float[] { 0.26F, 0.12F, 0.48F };
		}

		if (containsAny(itemName, "pecan", "meat", "mince", "cottage", "shepard")) {
			return new float[] { 0.40F, 0.18F, 0.08F };
		}

		if (itemName.contains("chickenpot")) {
			return new float[] { 0.74F, 0.54F, 0.26F };
		}

		return inferFoodColor(itemName);
	}

	protected static float[] getCakeFrostingColor(String itemName) {
		if (containsAny(itemName, "redvelvet", "cheesecake", "holidaycake", "lemondrizzle")) {
			return new float[] { 0.92F, 0.86F, 0.70F };
		}

		if (itemName.contains("chocolate")) {
			return new float[] { 0.18F, 0.08F, 0.03F };
		}

		if (itemName.contains("carrotcake")) {
			return new float[] { 0.90F, 0.82F, 0.62F };
		}

		if (itemName.contains("pineapple")) {
			return new float[] { 0.90F, 0.68F, 0.18F };
		}

		return new float[] { 0.84F, 0.70F, 0.42F };
	}

	protected static float[] inferDrinkColor(String itemName) {
		if (containsAny(itemName, "coffee", "hotchocolate", "cocoa")) {
			return new float[] { 0.20F, 0.10F, 0.04F };
		}

		if (equalsAny(itemName, "soysauceitem", "hoisinsauceitem")) {
			return new float[] { 0.18F, 0.08F, 0.03F };
		}

		if (equalsAny(itemName, "hotsauceitem", "sweetandsoursauceitem")) {
			return new float[] { 0.78F, 0.16F, 0.04F };
		}

		if (containsAny(itemName, "syrup", "honey")) {
			return new float[] { 0.74F, 0.38F, 0.08F };
		}

		if (containsAny(itemName, "oil")) {
			return new float[] { 0.82F, 0.68F, 0.20F };
		}

		if (itemName.contains("vinegar")) {
			return new float[] { 0.86F, 0.76F, 0.42F };
		}

		if (containsAny(itemName, "rootbeer", "cola")) {
			return new float[] { 0.22F, 0.10F, 0.04F };
		}

		if (itemName.contains("teaitem")) {
			return new float[] { 0.66F, 0.38F, 0.12F };
		}

		if (containsAny(itemName, "milkshake", "eggnog", "yogurt", "cream", "vanilla", "coconut")) {
			return new float[] { 0.90F, 0.84F, 0.66F };
		}

		return inferFoodColor(itemName);
	}

	protected static float[] inferFoodColor(String itemName) {
		if (containsAny(itemName, "cotton", "wovencotton")) {
			return new float[] { 0.82F, 0.80F, 0.70F };
		}

		if (containsAny(itemName, "wax", "honeycomb")) {
			return new float[] { 0.86F, 0.64F, 0.16F };
		}

		if (containsAny(itemName, "theatrebox", "popcorn")) {
			return new float[] { 0.82F, 0.68F, 0.34F };
		}

		if (itemName.contains("vanillabean")) {
			return new float[] { 0.20F, 0.10F, 0.04F };
		}

		if (containsAny(itemName, "barley", "beanitem", "oats", "rice", "rye", "soybean")) {
			return new float[] { 0.72F, 0.56F, 0.30F };
		}

		if (containsAny(itemName, "curryleaf", "spiceleaf", "tealeaf", "seaweed")) {
			return new float[] { 0.20F, 0.48F, 0.14F };
		}

		if (itemName.contains("mayo")) {
			return new float[] { 0.86F, 0.82F, 0.62F };
		}

		if (itemName.contains("mustard")) {
			return new float[] { 0.88F, 0.66F, 0.10F };
		}

		if (itemName.contains("chutney")) {
			return new float[] { 0.78F, 0.34F, 0.10F };
		}

		if (itemName.contains("chaoscookie")) {
			return new float[] { 0.18F, 0.12F, 0.24F };
		}

		if (itemName.contains("lavender")) {
			return new float[] { 0.76F, 0.66F, 0.92F };
		}

		if (itemName.contains("redvelvet")) {
			return new float[] { 0.62F, 0.04F, 0.04F };
		}

		if (itemName.contains("holidaycake")) {
			return new float[] { 0.86F, 0.82F, 0.62F };
		}

		if (itemName.contains("pistachio")) {
			return new float[] { 0.48F, 0.54F, 0.22F };
		}

		if (itemName.contains("cashew")) {
			return new float[] { 0.70F, 0.52F, 0.28F };
		}

		if (containsAny(itemName, "sweetandsour", "orangechicken", "orangec", "marmalade")) {
			return new float[] { 0.86F, 0.30F, 0.08F };
		}

		if (containsAny(itemName, "chocolate", "coffee", "cocoa", "peanut", "pecan", "walnut",
				"almond", "chestnut", "cinnamon", "mushroom", "gravy", "toast", "rye")) {
			return new float[] { 0.34F, 0.18F, 0.08F };
		}

		if (containsAny(itemName, "chicken", "turkey")) {
			return new float[] { 0.72F, 0.48F, 0.24F };
		}

		if (containsAny(itemName, "beef", "steak", "burger", "bacon", "ham", "sausage", "pork",
				"mutton", "turkey", "meat")) {
			return new float[] { 0.48F, 0.20F, 0.12F };
		}

		if (containsAny(itemName, "tomato", "strawberry", "raspberry", "cherry", "apple",
				"cranberry", "pomegranate", "watermelon", "pepper")) {
			return new float[] { 0.70F, 0.10F, 0.08F };
		}

		if (containsAny(itemName, "carrot", "pumpkin", "orange", "apricot", "sweetpotato", "yam",
				"mango", "peach")) {
			return new float[] { 0.86F, 0.42F, 0.10F };
		}

		if (containsAny(itemName, "potato", "turnip", "parsnip")) {
			return new float[] { 0.72F, 0.50F, 0.24F };
		}

		if (containsAny(itemName, "cheese", "corn", "lemon", "banana", "pineapple", "honey",
				"egg", "custard")) {
			return new float[] { 0.90F, 0.70F, 0.18F };
		}

		if (containsAny(itemName, "avocado", "pea", "leek", "cucumber", "spinach", "lettuce",
			"cabbage", "broccoli", "asparagus", "celery", "lime", "pickle", "vegetable",
			"salad", "curryleaf", "spiceleaf")) {
			return new float[] { 0.22F, 0.52F, 0.14F };
		}

		if (containsAny(itemName, "beet", "blueberry", "blackberry", "grape", "plum", "fig")) {
			return new float[] { 0.28F, 0.12F, 0.46F };
		}

		if (containsAny(itemName, "rice", "coconut", "cream", "vanilla", "yogurt", "milk")) {
			return new float[] { 0.84F, 0.78F, 0.58F };
		}

		if (containsAny(itemName, "fish", "calamari", "shrimp", "crab", "lobster")) {
			return new float[] { 0.78F, 0.56F, 0.48F };
		}

		return new float[] { 0.68F, 0.38F, 0.16F };
	}

	protected static float[] getFoodAccentColor(String itemName, float[] foodColor) {
		if (itemName.contains("theatrebox")) {
			return new float[] { 0.74F, 0.10F, 0.08F };
		}

		if (containsAny(itemName, "sweetandsour", "orangechicken", "orangec")) {
			return new float[] { 0.18F, 0.46F, 0.13F };
		}

		if (containsAny(itemName, "cheese", "corn", "egg", "lemon")) {
			return new float[] { 0.94F, 0.78F, 0.22F };
		}

		if (containsAny(itemName, "tomato", "pepper", "berry", "cherry", "apple")) {
			return new float[] { 0.75F, 0.10F, 0.08F };
		}

		if (containsAny(itemName, "bacon", "beef", "pork", "ham", "sausage")) {
			return new float[] { 0.38F, 0.14F, 0.08F };
		}

		if (foodColor[1] > foodColor[0]) {
			return new float[] { 0.90F, 0.70F, 0.18F };
		}

		return new float[] { 0.16F, 0.44F, 0.12F };
	}

	protected static float[] darken(float[] color, float amount) {
		return new float[] { color[0] * amount, color[1] * amount, color[2] * amount };
	}

	protected static float[] brighten(float[] color, float amount) {
		return new float[] { Math.min(1.0F, color[0] * amount), Math.min(1.0F, color[1] * amount),
			Math.min(1.0F, color[2] * amount) };
	}
}
