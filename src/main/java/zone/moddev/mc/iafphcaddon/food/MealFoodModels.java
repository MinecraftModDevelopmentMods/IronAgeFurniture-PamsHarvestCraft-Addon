package zone.moddev.mc.iafphcaddon.food;

import java.util.List;

import zone.moddev.mc.iafphcaddon.FoodShape.Box;

/** Plated meals and their ingredient arrangements adapted from the v1.0 donor. */
final class MealFoodModels extends FoodModelBuilder {
	MealFoodModels(List<Box> boxes) {
		super(boxes);
	}

	void renderPotatoPlateFood(String itemName) {
		if (containsAny(itemName, "mashedpotatoes", "garlicmashedpotatoes", "mashedsweetpotatoes")) {
			float[] potato = containsAny(itemName, "sweet") ? new float[] { 0.88F, 0.48F, 0.13F }
				: new float[] { 0.84F, 0.72F, 0.45F };
			float[] butter = new float[] { 0.94F, 0.78F, 0.22F };
			float[] green = new float[] { 0.18F, 0.48F, 0.16F };

			drawCuboid(-0.165D, 0.064D, -0.105D, 0.165D, 0.092D, 0.105D, darken(potato, 0.72F)[0],
				darken(potato, 0.72F)[1], darken(potato, 0.72F)[2]);
			drawCuboid(-0.135D, 0.092D, -0.080D, 0.060D, 0.150D, 0.080D, potato[0], potato[1],
				potato[2]);
			drawCuboid(-0.010D, 0.105D, -0.060D, 0.135D, 0.162D, 0.065D, brighten(potato, 1.08F)[0],
				brighten(potato, 1.08F)[1], brighten(potato, 1.08F)[2]);
			drawCuboid(-0.032D, 0.164D, -0.026D, 0.036D, 0.184D, 0.030D, butter[0], butter[1],
				butter[2]);
			drawCuboid(0.062D, 0.166D, 0.018D, 0.122D, 0.182D, 0.052D, green[0], green[1],
				green[2]);
			return;
		}

		if (containsAny(itemName, "roastpotatoes", "candiedsweetpotatoes", "potatocakes", "bakedturnips")) {
			float[] potato = containsAny(itemName, "sweet", "candied") ? new float[] { 0.88F, 0.44F, 0.10F }
				: new float[] { 0.78F, 0.58F, 0.28F };
			float[] skin = darken(potato, 0.62F);
			float[] glaze = containsAny(itemName, "candied") ? new float[] { 0.92F, 0.60F, 0.16F }
				: new float[] { 0.82F, 0.66F, 0.32F };

			drawCuboid(-0.155D, 0.064D, -0.090D, -0.060D, 0.126D, -0.010D, skin[0], skin[1],
				skin[2]);
			drawCuboid(-0.135D, 0.128D, -0.076D, -0.046D, 0.154D, 0.004D, potato[0], potato[1],
				potato[2]);
			drawCuboid(-0.025D, 0.064D, -0.105D, 0.070D, 0.126D, -0.020D, potato[0], potato[1],
				potato[2]);
			drawCuboid(-0.005D, 0.128D, -0.088D, 0.088D, 0.154D, -0.004D, glaze[0], glaze[1],
				glaze[2]);
			drawCuboid(0.075D, 0.064D, 0.010D, 0.160D, 0.122D, 0.095D, skin[0], skin[1],
				skin[2]);
			drawCuboid(0.090D, 0.124D, 0.022D, 0.174D, 0.150D, 0.108D, potato[0], potato[1],
				potato[2]);
			return;
		}

		boolean sweet = containsAny(itemName, "sweet");
		float[] skin = sweet ? new float[] { 0.52F, 0.22F, 0.10F }
			: new float[] { 0.46F, 0.28F, 0.13F };
		float[] flesh = sweet ? new float[] { 0.90F, 0.46F, 0.10F }
			: new float[] { 0.86F, 0.72F, 0.42F };
		float[] topping = containsAny(itemName, "tuna") ? new float[] { 0.72F, 0.64F, 0.52F }
			: new float[] { 0.94F, 0.78F, 0.24F };
		float[] toppingDark = containsAny(itemName, "loaded") ? new float[] { 0.42F, 0.16F, 0.08F }
			: darken(topping, 0.72F);
		float[] green = new float[] { 0.16F, 0.44F, 0.14F };

		drawCuboid(-0.210D, 0.064D, -0.075D, 0.210D, 0.090D, 0.075D, darken(skin, 0.58F)[0],
			darken(skin, 0.58F)[1], darken(skin, 0.58F)[2]);
		drawCuboid(-0.175D, 0.090D, -0.102D, 0.175D, 0.130D, 0.102D, skin[0], skin[1],
			skin[2]);
		drawCuboid(-0.220D, 0.096D, -0.068D, -0.160D, 0.126D, 0.068D, skin[0], skin[1],
			skin[2]);
		drawCuboid(0.160D, 0.096D, -0.068D, 0.220D, 0.126D, 0.068D, skin[0], skin[1],
			skin[2]);
		drawCuboid(-0.136D, 0.130D, -0.065D, 0.136D, 0.158D, 0.065D, flesh[0], flesh[1],
			flesh[2]);
		drawCuboid(-0.092D, 0.158D, -0.040D, 0.092D, 0.184D, 0.040D, brighten(flesh, 1.08F)[0],
			brighten(flesh, 1.08F)[1], brighten(flesh, 1.08F)[2]);
		drawCuboid(-0.038D, 0.186D, -0.028D, 0.042D, 0.206D, 0.030D, topping[0], topping[1],
			topping[2]);
		drawCuboid(0.054D, 0.184D, -0.030D, 0.112D, 0.202D, 0.030D, toppingDark[0],
			toppingDark[1], toppingDark[2]);
		drawCuboid(-0.118D, 0.182D, 0.020D, -0.056D, 0.198D, 0.056D, green[0], green[1],
			green[2]);
		drawCuboid(0.112D, 0.176D, 0.030D, 0.168D, 0.192D, 0.062D, green[0], green[1],
			green[2]);
	}

	void renderHarvestCraftPlate(String itemName) {
		renderPlateBase();

		if (itemName.contains("creepercookie")) {
			renderCreeperCookieFood();
		} else if (itemName.contains("creeperwings")) {
			renderCreeperWingsFood();
		} else if (containsAny(itemName, "sundayroast", "roastchicken", "potroast")) {
			renderRoastDinnerPlateFood(itemName);
		} else if (isPotatoPlateFoodName(itemName)) {
			renderPotatoPlateFood(itemName);
		} else if (itemName.contains("caramelapple")) {
			renderCaramelAppleFood();
		} else if (itemName.contains("pizza")) {
			renderPizzaFood();
		} else if (containsAny(itemName, "sweetandsour", "stirfry", "kungpao", "generaltso",
				"orangechicken", "sesamechicken", "teriyaki", "bakedbeans", "eggplantparm",
				"paneer")) {
			renderSaucedPlateFood(itemName);
		} else if (containsAny(itemName, "pancake", "waffle")) {
			renderPancakePlateFood(itemName);
		} else if (containsAny(itemName, "burger", "hotdog", "footlong")) {
			renderBurgerPlateFood(itemName);
		} else if (containsAny(itemName, "delightedmeal", "homestylelunch", "ploughmanslunch",
				"mcpam", "bbqplatter")) {
			renderComboPlateFood(itemName);
		} else if (containsAny(itemName, "taco", "burrito", "quesadilla", "fajita", "nachos",
				"nachoes", "tostada", "enchilada", "poppers", "tortilla", "wrap")) {
			renderWrapPlateFood(itemName);
		} else if (containsAny(itemName, "pasta", "noodlesitem", "spaghetti", "spagetti", "lasagna", "chowmein",
				"lomein", "macitem", "broccolimac")) {
			renderPastaPlateFood(itemName);
		} else if (containsAny(itemName, "sushi", "futomaki", "californiaroll", "dimsum", "dumpling",
				"springroll", "chikoroll", "sesameball")) {
			renderSmallRollPlateFood(itemName);
		} else if (containsAny(itemName, "sandwich", "toast", "grilledcheese",
				"celeryandpeanutbutter", "blt", "pbandj")) {
			renderStackedPlateFood(itemName);
		} else if (containsAny(itemName, "baconandeggs", "friedegg", "omelet", "omelette", "hash",
				"breakfast", "bangersandmash", "toadinthehole")) {
			renderBreakfastPlateFood(itemName);
		} else if (containsAny(itemName, "calamari", "clam", "crab", "crayfish", "fish", "frog",
				"lobster", "mussel", "octopus", "salmon", "sardine", "scallop", "shrimp",
				"snail")) {
			renderSeafoodPlateFood(itemName);
		} else if (containsAny(itemName, "ovenroastedcauliflower", "roastedrootveggiemedley")) {
			renderVegetablePlateFood(itemName);
		} else if (containsAny(itemName, "bacon", "beef", "charsiu", "chorizo", "chicken", "ham",
				"jerky", "kebab", "lamb", "meat", "mutton", "pepperoni", "pork", "rabbit",
				"ribs", "roast", "sausage", "steak", "suadero", "turkey", "turtle", "venison",
				"wings", "cookedtof")) {
			renderMeatPlateFood(itemName);
		} else if (containsAny(itemName, "grilled", "steamed", "stuffed", "glazed", "herbbutter",
				"cornonthecob", "marinated", "pickled", "veggiestrips", "strips", "bakedbeets",
				"braised", "friedonions", "friedpecanokra", "spicygreens", "summersquash",
				"okracreole", "peasandcelery", "sweetpickle", "zestyzucchini", "zucchinibake")) {
			renderVegetablePlateFood(itemName);
		} else if (containsAny(itemName, "pie", "cake", "cookie", "donut", "brownie", "muffin",
				"cupcake", "baritem", "baklava", "biscuit", "cracker", "pretzel", "bread",
				"cobbler", "croissant", "crumble", "damper", "fritter", "jaffa", "lamington",
				"lemonmeringue", "manjuu", "mochi", "naan", "pavlova", "pudding", "quiche",
				"roll", "scone", "snaps", "spicebun", "tart", "timtam", "trifle", "zeppole",
				"bananasplit", "candiedginger", "candiedlemon", "honeybun", "pasty",
				"poachedpear")) {
			new BakedFoodModels(boxes).renderBakedPlateFood(itemName);
		} else if (containsAny(itemName, "fries", "chips")) {
			renderFriesPlateFood();
		} else {
			renderGenericPlateFood(itemName);
		}
	}

	void renderPizzaFood() {
		float[] crust = new float[] { 0.66F, 0.38F, 0.16F };
		float[] cheese = new float[] { 0.94F, 0.76F, 0.22F };
		float[] tomato = new float[] { 0.70F, 0.12F, 0.08F };
		float[] herb = new float[] { 0.16F, 0.42F, 0.12F };

		drawCuboid(-0.205D, 0.064D, -0.135D, 0.205D, 0.088D, 0.135D, crust[0], crust[1],
			crust[2]);
		drawCuboid(-0.168D, 0.090D, -0.105D, 0.168D, 0.112D, 0.105D, cheese[0], cheese[1],
			cheese[2]);
		drawCuboid(-0.130D, 0.114D, -0.080D, -0.075D, 0.132D, -0.025D, tomato[0], tomato[1],
			tomato[2]);
		drawCuboid(0.048D, 0.114D, -0.054D, 0.104D, 0.132D, 0.000D, tomato[0], tomato[1],
			tomato[2]);
		drawCuboid(-0.018D, 0.114D, 0.045D, 0.040D, 0.132D, 0.096D, herb[0], herb[1], herb[2]);
	}

	void renderCaramelAppleFood() {
		float[] caramel = new float[] { 0.74F, 0.38F, 0.10F };
		float[] apple = new float[] { 0.70F, 0.12F, 0.08F };
		float[] stick = new float[] { 0.44F, 0.25F, 0.10F };
		float[] highlight = new float[] { 0.90F, 0.62F, 0.22F };

		drawCuboid(-0.035D, 0.064D, -0.145D, 0.000D, 0.230D, -0.110D, stick[0], stick[1],
			stick[2]);
		drawCuboid(-0.120D, 0.064D, -0.080D, 0.060D, 0.152D, 0.085D, caramel[0], caramel[1],
			caramel[2]);
		drawCuboid(-0.095D, 0.154D, -0.058D, 0.045D, 0.194D, 0.062D, highlight[0], highlight[1],
			highlight[2]);
		drawCuboid(0.070D, 0.064D, -0.072D, 0.175D, 0.136D, 0.070D, apple[0], apple[1],
			apple[2]);
		drawCuboid(0.082D, 0.138D, -0.048D, 0.152D, 0.164D, 0.050D, highlight[0], highlight[1],
			highlight[2]);
	}

	void renderCreeperCookieFood() {
		float[] green = new float[] { 0.26F, 0.60F, 0.12F };
		float[] darkGreen = new float[] { 0.08F, 0.28F, 0.05F };
		float[] face = new float[] { 0.02F, 0.08F, 0.02F };
		float[] highlight = new float[] { 0.42F, 0.74F, 0.20F };

		drawCuboid(-0.124D, 0.064D, -0.124D, 0.124D, 0.090D, 0.124D, darkGreen[0],
			darkGreen[1], darkGreen[2]);
		drawCuboid(-0.150D, 0.090D, -0.150D, 0.150D, 0.126D, 0.150D, green[0], green[1],
			green[2]);
		drawCuboid(-0.112D, 0.128D, -0.112D, -0.042D, 0.140D, -0.042D, face[0], face[1],
			face[2]);
		drawCuboid(0.042D, 0.128D, -0.112D, 0.112D, 0.140D, -0.042D, face[0], face[1],
			face[2]);
		drawCuboid(-0.034D, 0.128D, -0.026D, 0.034D, 0.140D, 0.054D, face[0], face[1],
			face[2]);
		drawCuboid(-0.078D, 0.128D, 0.044D, 0.078D, 0.140D, 0.116D, face[0], face[1],
			face[2]);
		drawCuboid(-0.142D, 0.126D, 0.104D, -0.060D, 0.138D, 0.138D, highlight[0],
			highlight[1], highlight[2]);
	}

	void renderCreeperWingsFood() {
		float[] green = new float[] { 0.16F, 0.50F, 0.10F };
		float[] darkGreen = new float[] { 0.06F, 0.23F, 0.04F };
		float[] pale = new float[] { 0.44F, 0.70F, 0.22F };
		float[] bone = new float[] { 0.82F, 0.76F, 0.58F };

		drawCuboid(-0.195D, 0.064D, -0.072D, -0.030D, 0.114D, 0.072D, darkGreen[0],
			darkGreen[1], darkGreen[2]);
		drawCuboid(-0.166D, 0.116D, -0.052D, -0.002D, 0.150D, 0.052D, green[0], green[1],
			green[2]);
		drawCuboid(-0.122D, 0.152D, -0.030D, -0.052D, 0.168D, 0.030D, pale[0], pale[1],
			pale[2]);
		drawCuboid(0.025D, 0.064D, -0.062D, 0.176D, 0.112D, 0.062D, green[0], green[1],
			green[2]);
		drawCuboid(0.046D, 0.114D, -0.044D, 0.196D, 0.146D, 0.044D, darkGreen[0],
			darkGreen[1], darkGreen[2]);
		drawCuboid(-0.012D, 0.128D, -0.014D, 0.055D, 0.146D, 0.014D, bone[0], bone[1],
			bone[2]);
	}

	void renderRoastDinnerPlateFood(String itemName) {
		float[] goldenSkin = new float[] { 0.86F, 0.46F, 0.12F };
		float[] roastMeat = itemName.contains("potroast") ? new float[] { 0.42F, 0.16F, 0.07F }
			: new float[] { 0.78F, 0.38F, 0.10F };
		float[] sear = darken(roastMeat, 0.62F);
		float[] bone = new float[] { 0.86F, 0.78F, 0.58F };
		float[] potato = new float[] { 0.82F, 0.62F, 0.30F };
		float[] carrot = new float[] { 0.86F, 0.34F, 0.08F };
		float[] greens = new float[] { 0.16F, 0.46F, 0.12F };
		float[] gravy = new float[] { 0.34F, 0.14F, 0.04F };

		if (itemName.contains("potroast")) {
			drawCuboid(-0.185D, 0.064D, -0.088D, 0.085D, 0.116D, 0.088D, sear);
			drawCuboid(-0.150D, 0.118D, -0.064D, 0.120D, 0.162D, 0.064D, roastMeat);
			drawCuboid(-0.060D, 0.164D, -0.038D, 0.052D, 0.184D, 0.038D, gravy);
			drawCuboid(0.116D, 0.064D, -0.105D, 0.184D, 0.118D, -0.040D, potato);
			drawCuboid(0.130D, 0.120D, -0.086D, 0.196D, 0.140D, -0.028D, brighten(potato, 1.08F));
			drawCuboid(0.115D, 0.064D, 0.018D, 0.192D, 0.116D, 0.078D, carrot);
			drawCuboid(0.030D, 0.064D, 0.070D, 0.125D, 0.104D, 0.118D, greens);
			return;
		}

		drawCuboid(-0.160D, 0.064D, -0.086D, 0.090D, 0.114D, 0.086D, sear);
		drawCuboid(-0.135D, 0.116D, -0.066D, 0.110D, 0.166D, 0.066D, goldenSkin);
		drawCuboid(-0.076D, 0.168D, -0.046D, 0.048D, 0.190D, 0.046D, brighten(goldenSkin, 1.10F));
		drawCuboid(0.092D, 0.076D, -0.104D, 0.178D, 0.132D, -0.036D, goldenSkin);
		drawCuboid(0.164D, 0.088D, -0.076D, 0.218D, 0.110D, -0.050D, bone);
		drawCuboid(0.082D, 0.074D, 0.034D, 0.166D, 0.126D, 0.104D, goldenSkin);
		drawCuboid(0.150D, 0.086D, 0.052D, 0.204D, 0.108D, 0.078D, bone);
		drawCuboid(-0.208D, 0.064D, -0.102D, -0.142D, 0.116D, -0.040D, potato);
		drawCuboid(-0.216D, 0.064D, 0.018D, -0.140D, 0.116D, 0.084D, greens);
		drawCuboid(-0.112D, 0.064D, 0.072D, -0.032D, 0.110D, 0.120D, carrot);
	}

	void renderSaucedPlateFood(String itemName) {
		float[] rice = new float[] { 0.86F, 0.80F, 0.62F };
		float[] sauce = containsAny(itemName, "sweetandsour", "orangechicken")
			? new float[] { 0.86F, 0.30F, 0.08F }
			: inferFoodColor(itemName);
		float[] green = new float[] { 0.18F, 0.46F, 0.13F };
		float[] meat = containsAny(itemName, "chicken", "turkey") ? new float[] { 0.72F, 0.48F, 0.24F }
			: new float[] { 0.48F, 0.20F, 0.12F };

		drawCuboid(-0.150D, 0.064D, -0.100D, 0.150D, 0.092D, 0.100D, rice[0], rice[1], rice[2]);
		drawCuboid(-0.115D, 0.094D, -0.070D, -0.035D, 0.145D, 0.020D, meat[0], meat[1],
			meat[2]);
		drawCuboid(-0.020D, 0.096D, -0.085D, 0.070D, 0.150D, -0.010D, sauce[0], sauce[1],
			sauce[2]);
		drawCuboid(0.060D, 0.092D, 0.010D, 0.145D, 0.140D, 0.082D, sauce[0], sauce[1],
			sauce[2]);
		drawCuboid(-0.135D, 0.146D, 0.030D, -0.065D, 0.164D, 0.075D, green[0], green[1],
			green[2]);
		drawCuboid(0.005D, 0.151D, 0.030D, 0.070D, 0.168D, 0.075D, green[0], green[1],
			green[2]);
	}

	void renderVegetablePlateFood(String itemName) {
		float[] food = inferFoodColor(itemName);
		float[] sear = containsAny(itemName, "grilled", "glazed")
			? new float[] { 0.48F, 0.24F, 0.08F }
			: darken(food, 0.72F);
		float[] accent = getFoodAccentColor(itemName, food);
		float[] pale = containsAny(itemName, "stuffed", "herbbutter")
			? new float[] { 0.86F, 0.76F, 0.46F }
			: brighten(food, 1.12F);

		drawCuboid(-0.170D, 0.064D, -0.090D, -0.065D, 0.120D, 0.080D, food[0], food[1],
			food[2]);
		drawCuboid(-0.154D, 0.122D, -0.068D, -0.080D, 0.146D, 0.058D, pale[0], pale[1],
			pale[2]);
		drawCuboid(-0.020D, 0.064D, -0.105D, 0.092D, 0.112D, 0.025D, sear[0], sear[1],
			sear[2]);
		drawCuboid(-0.002D, 0.114D, -0.090D, 0.112D, 0.142D, 0.042D, food[0], food[1],
			food[2]);
		drawCuboid(0.075D, 0.064D, 0.020D, 0.170D, 0.130D, 0.100D, accent[0], accent[1],
			accent[2]);
		drawCuboid(0.102D, 0.132D, 0.034D, 0.152D, 0.154D, 0.082D, pale[0], pale[1],
			pale[2]);
	}

	void renderStackedPlateFood(String itemName) {
		if (equalsAny(itemName, "beansontoastitem", "cheeseontoastitem", "cinnamontoastitem",
				"frenchtoastitem", "toastitem", "toastedwesternitem", "vegemiteontoastitem")) {
			renderToastPlateFood(itemName);
			return;
		}

		float[] bread = containsAny(itemName, "pancake", "waffle") ? new float[] { 0.76F, 0.50F, 0.22F }
			: new float[] { 0.72F, 0.47F, 0.24F };
		float[] filling = containsAny(itemName, "pancake", "waffle") ? new float[] { 0.88F, 0.67F, 0.24F }
			: inferFoodColor(itemName);
		float[] green = new float[] { 0.14F, 0.46F, 0.12F };
		float[] cheese = new float[] { 0.90F, 0.72F, 0.18F };

		drawCuboid(-0.185D, 0.064D, -0.112D, 0.185D, 0.098D, 0.112D, bread[0], bread[1],
			bread[2]);
		drawCuboid(-0.168D, 0.100D, -0.102D, 0.168D, 0.126D, 0.102D, filling[0], filling[1],
			filling[2]);
		drawCuboid(-0.178D, 0.128D, -0.108D, 0.178D, 0.144D, 0.108D, green[0], green[1],
			green[2]);
		drawCuboid(-0.160D, 0.146D, -0.094D, 0.160D, 0.162D, 0.094D, cheese[0], cheese[1],
			cheese[2]);
		drawCuboid(-0.180D, 0.164D, -0.106D, 0.180D, 0.198D, 0.106D, bread[0], bread[1],
			bread[2]);
	}

	void renderToastPlateFood(String itemName) {
		float[] crust = new float[] { 0.58F, 0.34F, 0.14F };
		float[] toast = new float[] { 0.78F, 0.58F, 0.28F };
		float[] topping = itemName.contains("beansontoast") ? new float[] { 0.72F, 0.18F, 0.06F }
			: itemName.contains("cheeseontoast") ? new float[] { 0.90F, 0.72F, 0.18F }
				: itemName.contains("cinnamontoast") ? new float[] { 0.34F, 0.18F, 0.08F }
					: itemName.contains("vegemite") ? new float[] { 0.12F, 0.06F, 0.02F }
						: new float[] { 0.92F, 0.80F, 0.34F };
		float[] garnish = itemName.contains("toastedwestern") ? new float[] { 0.70F, 0.12F, 0.08F }
			: brighten(topping, 1.12F);

		drawCuboid(-0.190D, 0.064D, -0.112D, 0.024D, 0.096D, 0.112D, crust);
		drawCuboid(-0.166D, 0.098D, -0.088D, 0.002D, 0.128D, 0.088D, toast);
		drawCuboid(-0.128D, 0.130D, -0.062D, -0.030D, 0.150D, 0.062D, topping);
		drawCuboid(0.040D, 0.064D, -0.108D, 0.206D, 0.094D, 0.108D, crust);
		drawCuboid(0.060D, 0.096D, -0.084D, 0.184D, 0.126D, 0.084D, toast);
		drawCuboid(0.080D, 0.128D, -0.056D, 0.164D, 0.148D, 0.056D, topping);

		if (!itemName.equals("toastitem")) {
			drawCuboid(-0.106D, 0.152D, -0.030D, -0.070D, 0.168D, 0.002D, garnish);
			drawCuboid(0.118D, 0.150D, 0.022D, 0.154D, 0.166D, 0.054D, garnish);
		}
	}

	void renderPancakePlateFood(String itemName) {
		float[] cake = itemName.contains("waffle") ? new float[] { 0.72F, 0.46F, 0.18F }
			: new float[] { 0.78F, 0.54F, 0.24F };
		float[] browned = darken(cake, 0.74F);
		float[] syrup = containsAny(itemName, "blueberry") ? new float[] { 0.24F, 0.10F, 0.42F }
			: new float[] { 0.46F, 0.20F, 0.06F };
		float[] butter = new float[] { 0.94F, 0.78F, 0.22F };

		drawCuboid(-0.170D, 0.064D, -0.105D, 0.170D, 0.090D, 0.105D, browned[0], browned[1],
			browned[2]);
		drawCuboid(-0.188D, 0.090D, -0.115D, 0.188D, 0.118D, 0.115D, cake[0], cake[1],
			cake[2]);
		drawCuboid(-0.165D, 0.118D, -0.098D, 0.165D, 0.144D, 0.098D, browned[0], browned[1],
			browned[2]);
		drawCuboid(-0.180D, 0.144D, -0.108D, 0.180D, 0.172D, 0.108D, cake[0], cake[1],
			cake[2]);
		drawCuboid(-0.092D, 0.174D, -0.052D, 0.092D, 0.194D, 0.052D, syrup[0], syrup[1],
			syrup[2]);
		drawCuboid(-0.030D, 0.196D, -0.026D, 0.040D, 0.218D, 0.032D, butter[0], butter[1],
			butter[2]);
		if (itemName.contains("waffle")) {
			drawCuboid(-0.132D, 0.198D, -0.082D, 0.132D, 0.206D, -0.062D, browned[0],
				browned[1], browned[2]);
			drawCuboid(-0.132D, 0.198D, 0.062D, 0.132D, 0.206D, 0.082D, browned[0],
				browned[1], browned[2]);
			drawCuboid(-0.072D, 0.198D, -0.090D, -0.052D, 0.206D, 0.090D, browned[0],
				browned[1], browned[2]);
			drawCuboid(0.052D, 0.198D, -0.090D, 0.072D, 0.206D, 0.090D, browned[0],
				browned[1], browned[2]);
		}
	}

	void renderBurgerPlateFood(String itemName) {
		float[] bun = new float[] { 0.72F, 0.44F, 0.18F };
		float[] meat = new float[] { 0.38F, 0.14F, 0.08F };
		float[] cheese = new float[] { 0.90F, 0.72F, 0.18F };
		float[] green = new float[] { 0.14F, 0.46F, 0.12F };
		float[] red = new float[] { 0.70F, 0.10F, 0.08F };

		if (containsAny(itemName, "hotdog", "footlong")) {
			drawCuboid(-0.220D, 0.064D, -0.065D, 0.220D, 0.102D, 0.065D, bun[0], bun[1],
				bun[2]);
			drawCuboid(-0.188D, 0.104D, -0.034D, 0.188D, 0.150D, 0.034D, meat[0], meat[1],
				meat[2]);
			drawCuboid(-0.170D, 0.152D, -0.014D, 0.170D, 0.166D, 0.014D, cheese[0],
				cheese[1], cheese[2]);
			drawCuboid(-0.130D, 0.168D, -0.020D, -0.060D, 0.184D, 0.020D, red[0], red[1],
				red[2]);
			drawCuboid(0.060D, 0.168D, -0.020D, 0.130D, 0.184D, 0.020D, red[0], red[1],
				red[2]);
			return;
		}

		float[] bunDark = darken(bun, 0.76F);
		float[] sesame = new float[] { 0.94F, 0.78F, 0.42F };

		drawCuboid(-0.128D, 0.064D, -0.114D, 0.128D, 0.088D, 0.114D, bunDark[0], bunDark[1],
			bunDark[2]);
		drawCuboid(-0.160D, 0.076D, -0.072D, 0.160D, 0.100D, 0.072D, bun[0], bun[1],
			bun[2]);
		drawCuboid(-0.150D, 0.102D, -0.118D, 0.150D, 0.130D, 0.118D, meat[0], meat[1],
			meat[2]);
		drawCuboid(-0.176D, 0.108D, -0.072D, 0.176D, 0.132D, 0.072D, darken(meat, 0.84F)[0],
			darken(meat, 0.84F)[1], darken(meat, 0.84F)[2]);
		drawCuboid(-0.122D, 0.134D, -0.094D, 0.122D, 0.148D, 0.094D, cheese[0], cheese[1],
			cheese[2]);
		drawCuboid(-0.154D, 0.136D, -0.044D, -0.112D, 0.152D, 0.008D, cheese[0], cheese[1],
			cheese[2]);
		drawCuboid(0.112D, 0.136D, -0.012D, 0.154D, 0.152D, 0.044D, cheese[0], cheese[1],
			cheese[2]);
		drawCuboid(-0.164D, 0.150D, -0.098D, 0.164D, 0.166D, -0.060D, green[0], green[1],
			green[2]);
		drawCuboid(-0.168D, 0.150D, 0.058D, 0.168D, 0.166D, 0.098D, green[0], green[1],
			green[2]);
		drawCuboid(-0.094D, 0.168D, -0.092D, -0.010D, 0.186D, -0.018D, red[0], red[1],
			red[2]);
		drawCuboid(0.024D, 0.168D, 0.018D, 0.108D, 0.186D, 0.092D, red[0], red[1],
			red[2]);
		drawCuboid(-0.142D, 0.188D, -0.104D, 0.142D, 0.218D, 0.104D, bun[0], bun[1],
			bun[2]);
		drawCuboid(-0.108D, 0.218D, -0.078D, 0.108D, 0.242D, 0.078D, brighten(bun, 1.08F)[0],
			brighten(bun, 1.08F)[1], brighten(bun, 1.08F)[2]);
		drawCuboid(-0.052D, 0.244D, -0.032D, -0.020D, 0.252D, -0.010D, sesame[0], sesame[1],
			sesame[2]);
		drawCuboid(0.022D, 0.244D, -0.006D, 0.054D, 0.252D, 0.016D, sesame[0], sesame[1],
			sesame[2]);
		drawCuboid(-0.010D, 0.244D, 0.040D, 0.022D, 0.252D, 0.062D, sesame[0], sesame[1],
			sesame[2]);
	}

	void renderComboPlateFood(String itemName) {
		float[] bread = new float[] { 0.72F, 0.48F, 0.22F };
		float[] meat = new float[] { 0.50F, 0.20F, 0.10F };
		float[] cheese = new float[] { 0.90F, 0.72F, 0.20F };
		float[] green = new float[] { 0.16F, 0.46F, 0.12F };
		float[] fried = new float[] { 0.90F, 0.68F, 0.18F };
		float[] red = new float[] { 0.68F, 0.10F, 0.08F };

		if (itemName.contains("mcpam")) {
			drawCuboid(-0.195D, 0.064D, -0.082D, -0.020D, 0.090D, 0.082D, darken(bread, 0.70F)[0],
				darken(bread, 0.70F)[1], darken(bread, 0.70F)[2]);
			drawCuboid(-0.175D, 0.092D, -0.066D, -0.040D, 0.116D, 0.066D, meat[0], meat[1],
				meat[2]);
			drawCuboid(-0.178D, 0.118D, -0.070D, -0.038D, 0.134D, 0.070D, cheese[0],
				cheese[1], cheese[2]);
			drawCuboid(-0.188D, 0.136D, -0.078D, -0.026D, 0.166D, 0.078D, bread[0], bread[1],
				bread[2]);
			drawCuboid(0.042D, 0.064D, -0.122D, 0.078D, 0.178D, -0.006D, fried[0], fried[1],
				fried[2]);
			drawCuboid(0.102D, 0.064D, -0.092D, 0.138D, 0.162D, 0.038D, fried[0], fried[1],
				fried[2]);
			drawCuboid(0.164D, 0.064D, -0.066D, 0.200D, 0.150D, 0.074D, fried[0], fried[1],
				fried[2]);
			return;
		}

		if (itemName.contains("ploughmans")) {
			drawCuboid(-0.196D, 0.064D, -0.110D, -0.060D, 0.124D, 0.050D, bread[0], bread[1],
				bread[2]);
			drawCuboid(-0.176D, 0.126D, -0.084D, -0.084D, 0.146D, 0.032D, darken(bread, 0.74F)[0],
				darken(bread, 0.74F)[1], darken(bread, 0.74F)[2]);
			drawCuboid(-0.015D, 0.064D, -0.090D, 0.100D, 0.126D, 0.020D, cheese[0], cheese[1],
				cheese[2]);
			drawCuboid(0.128D, 0.064D, -0.090D, 0.205D, 0.130D, -0.012D, red[0], red[1],
				red[2]);
			drawCuboid(0.110D, 0.064D, 0.042D, 0.205D, 0.100D, 0.086D, green[0], green[1],
				green[2]);
			return;
		}

		drawCuboid(-0.198D, 0.064D, -0.088D, -0.020D, 0.126D, 0.088D, darken(meat, 0.72F)[0],
			darken(meat, 0.72F)[1], darken(meat, 0.72F)[2]);
		drawCuboid(-0.178D, 0.128D, -0.066D, -0.042D, 0.152D, 0.066D, meat[0], meat[1],
			meat[2]);
		drawCuboid(0.026D, 0.064D, -0.110D, 0.115D, 0.124D, -0.024D, fried[0], fried[1],
			fried[2]);
		drawCuboid(0.044D, 0.126D, -0.092D, 0.100D, 0.146D, -0.042D, brighten(fried, 1.08F)[0],
			brighten(fried, 1.08F)[1], brighten(fried, 1.08F)[2]);
		drawCuboid(0.042D, 0.064D, 0.030D, 0.138D, 0.112D, 0.110D, green[0], green[1],
			green[2]);
		drawCuboid(0.152D, 0.064D, 0.010D, 0.210D, 0.126D, 0.072D, red[0], red[1], red[2]);
	}

	void renderWrapPlateFood(String itemName) {
		float[] tortilla = new float[] { 0.78F, 0.62F, 0.34F };
		float[] browned = new float[] { 0.56F, 0.32F, 0.12F };
		float[] meat = inferFoodColor(itemName);
		float[] green = new float[] { 0.14F, 0.46F, 0.12F };
		float[] tomato = new float[] { 0.70F, 0.10F, 0.08F };
		float[] cheese = new float[] { 0.90F, 0.72F, 0.18F };

		if (containsAny(itemName, "nachos", "nachoes", "tostada")) {
			drawCuboid(-0.170D, 0.064D, -0.104D, -0.055D, 0.102D, -0.012D, tortilla[0],
				tortilla[1], tortilla[2]);
			drawCuboid(-0.035D, 0.070D, -0.080D, 0.080D, 0.108D, 0.020D, browned[0],
				browned[1], browned[2]);
			drawCuboid(0.060D, 0.064D, 0.000D, 0.170D, 0.102D, 0.098D, tortilla[0],
				tortilla[1], tortilla[2]);
			drawCuboid(-0.060D, 0.110D, -0.030D, 0.050D, 0.134D, 0.050D, cheese[0],
				cheese[1], cheese[2]);
			drawCuboid(0.056D, 0.126D, 0.030D, 0.118D, 0.144D, 0.076D, tomato[0], tomato[1],
				tomato[2]);
			return;
		}

		drawCuboid(-0.205D, 0.064D, -0.070D, 0.205D, 0.104D, 0.070D, browned[0], browned[1],
			browned[2]);
		drawCuboid(-0.190D, 0.104D, -0.090D, 0.190D, 0.152D, 0.090D, tortilla[0],
			tortilla[1], tortilla[2]);
		drawCuboid(-0.150D, 0.154D, -0.040D, -0.030D, 0.178D, 0.040D, meat[0], meat[1],
			meat[2]);
		drawCuboid(-0.010D, 0.154D, -0.052D, 0.084D, 0.176D, 0.052D, green[0], green[1],
			green[2]);
		drawCuboid(0.078D, 0.156D, -0.030D, 0.146D, 0.178D, 0.030D, tomato[0], tomato[1],
			tomato[2]);
		drawCuboid(-0.174D, 0.180D, -0.018D, 0.170D, 0.194D, 0.018D, cheese[0], cheese[1],
			cheese[2]);
	}

	void renderPastaPlateFood(String itemName) {
		float[] pasta = new float[] { 0.82F, 0.68F, 0.38F };
		float[] sauce = containsAny(itemName, "lasagna", "spagetti", "spaghetti")
			? new float[] { 0.70F, 0.12F, 0.08F }
			: inferFoodColor(itemName);
		float[] cheese = new float[] { 0.90F, 0.72F, 0.18F };
		float[] herb = new float[] { 0.16F, 0.42F, 0.12F };
		float[] meat = new float[] { 0.38F, 0.14F, 0.08F };

		if (itemName.contains("lasagna")) {
			drawCuboid(-0.180D, 0.064D, -0.108D, 0.180D, 0.092D, 0.108D, pasta[0], pasta[1],
				pasta[2]);
			drawCuboid(-0.165D, 0.094D, -0.096D, 0.165D, 0.118D, 0.096D, sauce[0],
				sauce[1], sauce[2]);
			drawCuboid(-0.175D, 0.120D, -0.102D, 0.175D, 0.146D, 0.102D, pasta[0],
				pasta[1], pasta[2]);
			drawCuboid(-0.145D, 0.148D, -0.080D, 0.145D, 0.166D, 0.080D, cheese[0],
				cheese[1], cheese[2]);
			return;
		}

		drawCuboid(-0.160D, 0.064D, -0.100D, 0.160D, 0.088D, 0.100D, darken(pasta, 0.72F)[0],
			darken(pasta, 0.72F)[1], darken(pasta, 0.72F)[2]);
		drawCuboid(-0.185D, 0.088D, -0.085D, 0.145D, 0.112D, -0.050D, pasta[0], pasta[1],
			pasta[2]);
		drawCuboid(-0.145D, 0.114D, -0.025D, 0.185D, 0.138D, 0.010D, pasta[0], pasta[1],
			pasta[2]);
		drawCuboid(-0.175D, 0.140D, 0.045D, 0.155D, 0.164D, 0.080D, pasta[0], pasta[1],
			pasta[2]);
		drawCuboid(-0.065D, 0.166D, -0.045D, 0.080D, 0.190D, 0.050D, sauce[0], sauce[1],
			sauce[2]);
		if (containsAny(itemName, "meatball", "meatballs")) {
			drawCuboid(-0.120D, 0.168D, -0.018D, -0.066D, 0.212D, 0.036D, meat[0], meat[1],
				meat[2]);
			drawCuboid(0.095D, 0.166D, 0.020D, 0.150D, 0.210D, 0.074D, meat[0], meat[1],
				meat[2]);
		}
		drawCuboid(0.012D, 0.190D, -0.080D, 0.078D, 0.206D, -0.040D, herb[0], herb[1],
			herb[2]);
	}

	void renderSmallRollPlateFood(String itemName) {
		float[] wrapper = containsAny(itemName, "sushi", "futomaki", "californiaroll")
			? new float[] { 0.08F, 0.12F, 0.08F }
			: new float[] { 0.78F, 0.62F, 0.34F };
		float[] filling = containsAny(itemName, "sushi", "futomaki", "californiaroll")
			? new float[] { 0.86F, 0.80F, 0.62F }
			: inferFoodColor(itemName);
		float[] accent = containsAny(itemName, "sushi", "futomaki", "californiaroll")
			? new float[] { 0.72F, 0.14F, 0.08F }
			: getFoodAccentColor(itemName, filling);

		drawCuboid(-0.170D, 0.064D, -0.088D, -0.075D, 0.132D, 0.006D, wrapper[0],
			wrapper[1], wrapper[2]);
		drawCuboid(-0.150D, 0.132D, -0.068D, -0.095D, 0.156D, -0.014D, filling[0],
			filling[1], filling[2]);
		drawCuboid(-0.010D, 0.064D, -0.070D, 0.085D, 0.132D, 0.025D, wrapper[0],
			wrapper[1], wrapper[2]);
		drawCuboid(0.010D, 0.132D, -0.050D, 0.064D, 0.156D, 0.006D, filling[0], filling[1],
			filling[2]);
		drawCuboid(0.090D, 0.064D, 0.018D, 0.172D, 0.126D, 0.098D, wrapper[0], wrapper[1],
			wrapper[2]);
		drawCuboid(0.110D, 0.128D, 0.036D, 0.154D, 0.150D, 0.080D, accent[0], accent[1],
			accent[2]);
	}

	void renderBreakfastPlateFood(String itemName) {
		float[] egg = new float[] { 0.92F, 0.90F, 0.74F };
		float[] yolk = new float[] { 0.94F, 0.66F, 0.12F };
		float[] meat = new float[] { 0.44F, 0.16F, 0.08F };
		float[] hash = new float[] { 0.74F, 0.50F, 0.22F };

		drawCuboid(-0.175D, 0.064D, -0.094D, -0.030D, 0.100D, 0.040D, egg[0], egg[1],
			egg[2]);
		drawCuboid(-0.122D, 0.102D, -0.038D, -0.066D, 0.132D, 0.016D, yolk[0], yolk[1],
			yolk[2]);
		drawCuboid(0.030D, 0.064D, -0.098D, 0.175D, 0.092D, -0.058D, meat[0], meat[1],
			meat[2]);
		drawCuboid(0.014D, 0.098D, -0.044D, 0.158D, 0.126D, -0.004D, meat[0], meat[1],
			meat[2]);
		drawCuboid(-0.020D, 0.064D, 0.040D, 0.158D, 0.108D, 0.118D, hash[0], hash[1],
			hash[2]);
		drawCuboid(0.016D, 0.110D, 0.058D, 0.128D, 0.132D, 0.102D, darken(hash, 0.72F)[0],
			darken(hash, 0.72F)[1], darken(hash, 0.72F)[2]);
	}

	void renderSeafoodPlateFood(String itemName) {
		float[] fish = inferFoodColor(itemName);
		float[] pale = brighten(fish, 1.12F);
		float[] shell = containsAny(itemName, "crab", "crayfish", "lobster", "shrimp")
			? new float[] { 0.82F, 0.28F, 0.12F }
			: darken(fish, 0.70F);
		float[] lemon = new float[] { 0.92F, 0.78F, 0.20F };

		if (containsAny(itemName, "crab", "crayfish", "lobster", "shrimp")) {
			drawCuboid(-0.170D, 0.064D, -0.072D, -0.045D, 0.118D, 0.072D, shell[0],
				shell[1], shell[2]);
			drawCuboid(-0.035D, 0.074D, -0.055D, 0.082D, 0.124D, 0.055D, shell[0],
				shell[1], shell[2]);
			drawCuboid(0.090D, 0.066D, -0.035D, 0.175D, 0.108D, 0.035D, shell[0],
				shell[1], shell[2]);
			drawCuboid(-0.110D, 0.122D, -0.035D, -0.056D, 0.144D, 0.035D, pale[0],
				pale[1], pale[2]);
		} else {
			drawCuboid(-0.185D, 0.064D, -0.074D, 0.175D, 0.102D, 0.074D, darken(fish, 0.72F)[0],
				darken(fish, 0.72F)[1], darken(fish, 0.72F)[2]);
			drawCuboid(-0.155D, 0.104D, -0.056D, 0.138D, 0.136D, 0.056D, fish[0], fish[1],
				fish[2]);
			drawCuboid(-0.120D, 0.138D, -0.038D, -0.050D, 0.154D, 0.038D, pale[0],
				pale[1], pale[2]);
			drawCuboid(0.018D, 0.138D, -0.038D, 0.088D, 0.154D, 0.038D, pale[0],
				pale[1], pale[2]);
		}
		drawCuboid(0.090D, 0.146D, 0.052D, 0.160D, 0.166D, 0.092D, lemon[0], lemon[1],
			lemon[2]);
	}

	void renderMeatPlateFood(String itemName) {
		float[] meat = inferFoodColor(itemName);
		float[] sear = darken(meat, 0.62F);
		float[] glaze = containsAny(itemName, "honey", "maple", "bbq", "char") ? new float[] { 0.72F, 0.32F, 0.08F }
			: brighten(meat, 1.10F);
		float[] bone = new float[] { 0.84F, 0.78F, 0.58F };

		if (containsAny(itemName, "ribs", "wings")) {
			drawCuboid(-0.180D, 0.064D, -0.088D, -0.060D, 0.116D, -0.012D, meat[0], meat[1],
				meat[2]);
			drawCuboid(-0.150D, 0.118D, -0.052D, -0.025D, 0.136D, -0.032D, bone[0],
				bone[1], bone[2]);
			drawCuboid(-0.010D, 0.064D, -0.064D, 0.118D, 0.116D, 0.010D, glaze[0],
				glaze[1], glaze[2]);
			drawCuboid(0.022D, 0.118D, -0.028D, 0.150D, 0.136D, -0.008D, bone[0],
				bone[1], bone[2]);
			drawCuboid(0.065D, 0.064D, 0.030D, 0.176D, 0.112D, 0.100D, meat[0], meat[1],
				meat[2]);
			return;
		}

		if (containsAny(itemName, "bacon", "jerky", "sausage", "chorizo", "pepperoni")) {
			drawCuboid(-0.190D, 0.064D, -0.090D, 0.140D, 0.096D, -0.050D, sear[0], sear[1],
				sear[2]);
			drawCuboid(-0.150D, 0.102D, -0.030D, 0.180D, 0.134D, 0.010D, meat[0], meat[1],
				meat[2]);
			drawCuboid(-0.180D, 0.140D, 0.030D, 0.150D, 0.172D, 0.070D, glaze[0],
				glaze[1], glaze[2]);
			return;
		}

		drawCuboid(-0.175D, 0.064D, -0.090D, 0.080D, 0.120D, 0.090D, sear[0], sear[1],
			sear[2]);
		drawCuboid(-0.140D, 0.122D, -0.064D, 0.105D, 0.154D, 0.064D, meat[0], meat[1],
			meat[2]);
		drawCuboid(0.090D, 0.064D, -0.064D, 0.170D, 0.136D, 0.064D, meat[0], meat[1],
			meat[2]);
		drawCuboid(-0.055D, 0.156D, -0.040D, 0.035D, 0.174D, 0.040D, glaze[0], glaze[1],
			glaze[2]);
	}

	void renderFriesPlateFood() {
		float[] fried = new float[] { 0.91F, 0.72F, 0.26F };
		float[] browned = new float[] { 0.72F, 0.44F, 0.12F };

		drawCuboid(-0.150D, 0.064D, -0.100D, -0.106D, 0.160D, 0.096D, fried[0], fried[1],
			fried[2]);
		drawCuboid(-0.075D, 0.064D, -0.120D, -0.032D, 0.178D, 0.076D, browned[0], browned[1],
			browned[2]);
		drawCuboid(0.000D, 0.064D, -0.094D, 0.044D, 0.166D, 0.108D, fried[0], fried[1],
			fried[2]);
		drawCuboid(0.075D, 0.064D, -0.104D, 0.118D, 0.154D, 0.088D, fried[0], fried[1],
			fried[2]);
	}

	void renderGenericPlateFood(String itemName) {
		float[] food = inferFoodColor(itemName);
		float[] accent = getFoodAccentColor(itemName, food);

		float[] base = darken(food, 0.78F);

		drawCuboid(-0.150D, 0.064D, -0.096D, 0.150D, 0.092D, 0.096D, base[0], base[1], base[2]);
		drawCuboid(-0.125D, 0.094D, -0.072D, -0.032D, 0.142D, 0.020D, food[0], food[1], food[2]);
		drawCuboid(0.000D, 0.098D, -0.082D, 0.096D, 0.152D, 0.012D, food[0], food[1], food[2]);
		drawCuboid(0.054D, 0.092D, 0.020D, 0.132D, 0.136D, 0.080D, food[0], food[1], food[2]);
		drawCuboid(-0.110D, 0.144D, 0.034D, -0.048D, 0.164D, 0.078D, accent[0], accent[1],
			accent[2]);
		drawCuboid(0.030D, 0.154D, 0.026D, 0.092D, 0.174D, 0.076D, accent[0], accent[1],
			accent[2]);
	}
}
