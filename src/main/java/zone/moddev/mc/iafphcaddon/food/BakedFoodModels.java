package zone.moddev.mc.iafphcaddon.food;

import java.util.List;

import zone.moddev.mc.iafphcaddon.FoodShape.Box;

/** Pastries and baked desserts adapted from the v1.0 donor. */
final class BakedFoodModels extends FoodModelBuilder {
	BakedFoodModels(List<Box> boxes) {
		super(boxes);
	}

	void wholeCake(String name) {
		float[] crumb = containsAny(name, "cheesecake") ? new float[] {0.91F, 0.84F, 0.64F} : inferFoodColor(name);
		float[] cream = getCakeFrostingColor(name);
		if (name.contains("pavlova")) {
			crumb = new float[] {0.91F, 0.87F, 0.76F};
			cream = new float[] {0.96F, 0.92F, 0.83F};
		} else if (name.contains("lamington")) {
			crumb = new float[] {0.22F, 0.10F, 0.05F};
			cream = new float[] {0.88F, 0.84F, 0.72F};
		}
		float[] crust = new float[] {0.52F, 0.32F, 0.14F};
		boolean fruitGlaze = containsAny(name, "cherrycheesecake", "pumpkincheesecake", "pineapple");
		float[] glaze = fruitGlaze ? inferFoodColor(name) : cream;

		drawCuboid(-0.265, 0, -0.25, 0.265, 0.014, 0.25, new float[] {0.83F, 0.81F, 0.75F});
		drawCuboid(-0.24, 0.014, -0.225, 0.24, 0.05, 0.225, crust);
		drawCuboid(-0.23, 0.05, -0.215, 0.23, 0.20, 0.215, crumb);
		if (!name.contains("cheesecake")) {
			drawCuboid(-0.231, 0.115, -0.216, 0.231, 0.137, 0.216, cream);
		}
		drawCuboid(-0.235, 0.20, -0.22, 0.235, 0.231, 0.22, glaze);
		for (int i = 0; i < 4; i++) {
			double x = (i % 2 == 0 ? -1 : 1) * 0.145;
			double z = (i < 2 ? -1 : 1) * 0.125;
			drawCuboid(x - 0.035, 0.231, z - 0.03, x + 0.035, 0.25, z + 0.03, cream);
			if (name.contains("cherry")) {
				drawCuboid(x - 0.016, 0.25, z - 0.016, x + 0.016, 0.27, z + 0.016, new float[] {0.60F, 0.025F, 0.035F});
			}
		}
		if (name.contains("chocolate") || name.contains("holiday")) {
			for (int i = 0; i < 9; i++) {
				double x = -0.14 + (i % 3) * 0.14;
				double z = -0.11 + (i / 3) * 0.11;
				drawCuboid(x, 0.232, z, x + 0.025, 0.248, z + 0.012,
					i % 2 == 0 ? new float[] {0.80F, 0.10F, 0.12F} : new float[] {0.25F, 0.60F, 0.15F});
			}
		}
	}

	void singleMuffin(String name) {
		float[] cake = inferFoodColor(name);
		float[] crust = new float[] {0.73F, 0.49F, 0.22F};
		drawCuboid(-0.105, 0, -0.10, 0.105, 0.085, 0.10, new float[] {0.54F, 0.46F, 0.34F});
		drawCuboid(-0.13, 0.085, -0.12, 0.13, 0.15, 0.12, crust);
		drawCuboid(-0.09, 0.15, -0.085, 0.09, 0.18, 0.085, brighten(crust, 1.12F));
		for (int i = 0; i < 3; i++) {
			double x = (i - 1) * 0.055;
			drawCuboid(x - 0.015, 0.18, -0.025, x + 0.015, 0.194, 0.005, cake);
		}
	}

	void singlePretzel(String name) {
		float[] dough = new float[] {0.70F, 0.41F, 0.14F};
		float[] pale = brighten(dough, 1.15F);
		for (int side : new int[] {-1, 1}) {
			double centre = side * 0.08;
			drawCuboid(centre - 0.06, 0, -0.09, centre + 0.06, 0.045, -0.06, dough);
			drawCuboid(centre - 0.06, 0, -0.06, centre - 0.03, 0.045, 0.05, dough);
			drawCuboid(centre + 0.03, 0, -0.06, centre + 0.06, 0.045, 0.05, pale);
		}
		drawCuboid(-0.11, 0, 0.05, 0.11, 0.045, 0.09, pale);
		for (int i = 0; i < 4; i++) {
			double x = -0.08 + i * 0.04;
			double z = -0.065 + i * 0.035;
			drawCuboid(x, 0.045, z, x + 0.035, 0.072, z + 0.04, dough);
			drawCuboid(-x - 0.035, 0.073, z, -x, 0.100, z + 0.04, pale);
		}
		float[] salt = new float[] {0.95F, 0.91F, 0.81F};
		drawCuboid(-0.11, 0.045, -0.06, -0.097, 0.059, -0.047, salt);
		drawCuboid(0.10, 0.045, 0.025, 0.113, 0.059, 0.038, salt);
		if (name.contains("mustard")) {
			drawCuboid(-0.025, 0.073, 0.045, 0.025, 0.085, 0.075, new float[] {0.88F, 0.67F, 0.12F});
		}
	}

	void renderBakedPlateFood(String itemName) {
		if (itemName.contains("chaoscookie")) {
			renderDecoratedCookieFood(new float[] { 0.18F, 0.12F, 0.24F },
				new float[] { 0.64F, 0.38F, 0.90F });
			return;
		}

		if (itemName.contains("lavendershortbread")) {
			renderDecoratedCookieFood(new float[] { 0.76F, 0.66F, 0.92F },
				new float[] { 0.46F, 0.26F, 0.66F });
			return;
		}

		if (itemName.contains("fairybread")) {
			renderFairyBreadFood();
			return;
		}

		if (containsAny(itemName, "cookie", "shortbread", "snaps")) {
			renderCookiePlateFood(itemName);
		} else if (itemName.contains("donut")) {
			renderDonutPlateFood(itemName);
		} else if (containsAny(itemName, "ricecake", "mochi", "manjuu")) {
			renderRiceCakePlateFood(itemName);
		} else if (containsAny(itemName, "pie", "quiche", "pasty")) {
			renderPiePlateFood(itemName);
		} else if (containsAny(itemName, "cake", "cheesecake", "cupcake", "muffin", "lamington",
				"pavlova")) {
			renderCakePlateFood(itemName);
		} else if (containsAny(itemName, "roll", "honeybun", "spicebun")) {
			renderBakedRollPlateFood(itemName);
		} else if (itemName.contains("pretzel")) {
			renderPretzelPlateFood(itemName);
		} else if (itemName.contains("croissant")) {
			renderCroissantPlateFood();
		} else if (containsAny(itemName, "bread", "biscuit", "cracker", "scone", "naan", "damper",
				"cornbread", "gingerbread")) {
			renderBreadPlateFood(itemName);
		} else if (containsAny(itemName, "fritter", "hushpuppies", "zeppole", "potatocakes")) {
			renderFriedBitesPlateFood(itemName);
		} else if (containsAny(itemName, "pudding", "trifle", "bananasplit", "yorkshire")) {
			renderPuddingPlateFood(itemName);
		} else if (containsAny(itemName, "baklava", "brownie", "baritem", "cobbler", "crumble",
				"jaffa", "tart", "timtam")) {
			renderSquareSweetPlateFood(itemName);
		} else if (containsAny(itemName, "candiedginger", "candiedlemon", "poachedpear")) {
			renderCandiedFruitPlateFood(itemName);
		} else {
			renderPastryFallbackFood(itemName);
		}
	}

	void renderCookiePlateFood(String itemName) {
		if (itemName.contains("creamcookie")) {
			float[] cookie = new float[] { 0.18F, 0.09F, 0.04F };
			float[] cream = new float[] { 0.88F, 0.82F, 0.64F };

			renderSmallCookieDisc(0.000D, 0.000D, 0.155D, 0.122D, 0.064D, 0.030D,
				darken(cookie, 0.60F), cookie);
			drawCuboid(-0.130D, 0.096D, -0.090D, 0.130D, 0.116D, 0.090D, cream);
			renderSmallCookieDisc(0.000D, 0.000D, 0.145D, 0.112D, 0.118D, 0.026D,
				darken(cookie, 0.68F), cookie);
			return;
		}

		float[] cookie = containsAny(itemName, "peanutbutter") ? new float[] { 0.62F, 0.44F, 0.18F }
			: containsAny(itemName, "raisin") ? new float[] { 0.62F, 0.42F, 0.20F }
				: new float[] { 0.68F, 0.48F, 0.24F };
		float[] chip = containsAny(itemName, "raisin") ? new float[] { 0.22F, 0.10F, 0.28F }
			: new float[] { 0.18F, 0.08F, 0.03F };

		renderSmallCookieDisc(-0.072D, -0.040D, 0.108D, 0.086D, 0.064D, 0.034D,
			darken(cookie, 0.70F), cookie);
		renderSmallCookieDisc(0.078D, 0.020D, 0.104D, 0.084D, 0.070D, 0.032D,
			darken(cookie, 0.70F), brighten(cookie, 1.06F));
		drawCuboid(-0.128D, 0.102D, -0.072D, -0.102D, 0.116D, -0.048D, chip);
		drawCuboid(-0.048D, 0.102D, -0.018D, -0.022D, 0.116D, 0.006D, chip);
		drawCuboid(0.040D, 0.106D, -0.010D, 0.066D, 0.120D, 0.014D, chip);
		drawCuboid(0.100D, 0.106D, 0.040D, 0.126D, 0.120D, 0.064D, chip);

		if (itemName.contains("peanutbutter")) {
			float[] fork = darken(cookie, 0.62F);
			drawCuboid(-0.128D, 0.118D, 0.036D, -0.010D, 0.128D, 0.052D, fork);
			drawCuboid(-0.070D, 0.118D, -0.028D, 0.044D, 0.128D, -0.012D, fork);
			drawCuboid(0.020D, 0.122D, 0.070D, 0.130D, 0.132D, 0.086D, fork);
		}
	}

	void renderDonutPlateFood(String itemName) {
		float[] dough = new float[] { 0.68F, 0.48F, 0.24F };
		float[] icing = null;

		if (itemName.contains("jellydonut")) {
			float[] paleDough = new float[] { 0.82F, 0.68F, 0.42F };
			float[] jelly = containsAny(itemName, "grape", "blueberry", "blackberry")
				? new float[] { 0.30F, 0.10F, 0.44F }
				: new float[] { 0.74F, 0.06F, 0.08F };

			renderSmallCookieDisc(0.000D, 0.000D, 0.160D, 0.125D, 0.064D, 0.052D,
				darken(paleDough, 0.72F), paleDough);
			drawCuboid(-0.050D, 0.118D, -0.035D, 0.054D, 0.142D, 0.038D, jelly);
			drawCuboid(-0.022D, 0.144D, -0.014D, 0.026D, 0.154D, 0.018D, brighten(jelly, 1.18F));
			return;
		}

		if (itemName.contains("chocolate")) {
			icing = new float[] { 0.18F, 0.08F, 0.03F };
		} else if (itemName.contains("frosted")) {
			icing = new float[] { 0.94F, 0.74F, 0.78F };
		} else if (itemName.contains("powdered")) {
			icing = new float[] { 0.90F, 0.86F, 0.74F };
		} else if (containsAny(itemName, "cinnamon", "sugar")) {
			icing = new float[] { 0.72F, 0.42F, 0.16F };
		}

		renderDonutRing(0.000D, 0.000D, dough, icing);
		if (itemName.contains("frosted")) {
			drawCuboid(-0.090D, 0.128D, -0.095D, -0.062D, 0.140D, -0.070D, 0.94F, 0.18F, 0.24F);
			drawCuboid(0.054D, 0.128D, -0.088D, 0.082D, 0.140D, -0.064D, 0.18F, 0.54F, 0.22F);
			drawCuboid(0.076D, 0.128D, 0.055D, 0.104D, 0.140D, 0.080D, 0.24F, 0.34F, 0.90F);
		}
	}

	void renderPiePlateFood(String itemName) {
		if (itemName.contains("pasty")) {
			renderPastyPlateFood();
			return;
		}

		float[] tin = new float[] { 0.46F, 0.46F, 0.44F };
		float[] crust = new float[] { 0.72F, 0.48F, 0.22F };
		float[] filling = getPieFillingColor(itemName);
		boolean savory = containsAny(itemName, "chickenpot", "cottagepie", "meatpie", "mincepie",
			"shepardspie", "spinachpie", "quiche");

		drawCuboid(-0.190D, 0.064D, -0.126D, 0.190D, 0.084D, 0.126D, darken(tin, 0.62F));
		drawCuboid(-0.170D, 0.086D, -0.110D, 0.170D, 0.112D, 0.110D, tin);
		drawCuboid(-0.150D, 0.114D, -0.098D, 0.150D, 0.144D, 0.098D, crust);
		drawCuboid(-0.112D, 0.146D, -0.070D, 0.112D, 0.168D, 0.070D, filling);
		drawCuboid(-0.170D, 0.146D, -0.112D, 0.170D, 0.170D, -0.084D, crust);
		drawCuboid(-0.170D, 0.146D, 0.084D, 0.170D, 0.170D, 0.112D, crust);
		drawCuboid(-0.170D, 0.146D, -0.112D, -0.142D, 0.170D, 0.112D, crust);
		drawCuboid(0.142D, 0.146D, -0.112D, 0.170D, 0.170D, 0.112D, crust);

		if (savory) {
			float[] topping = containsAny(itemName, "cottagepie", "shepardspie")
				? new float[] { 0.82F, 0.70F, 0.42F } : brighten(filling, 1.12F);
			drawCuboid(-0.086D, 0.170D, -0.054D, 0.086D, 0.188D, 0.054D, topping);
			drawCuboid(-0.134D, 0.172D, 0.036D, -0.072D, 0.188D, 0.078D, topping);
			drawCuboid(0.072D, 0.172D, -0.080D, 0.134D, 0.188D, -0.038D, topping);
		} else {
			drawCuboid(-0.116D, 0.170D, -0.020D, 0.116D, 0.184D, 0.002D, crust);
			drawCuboid(-0.016D, 0.170D, -0.070D, 0.006D, 0.184D, 0.070D, crust);
			drawCuboid(-0.080D, 0.186D, -0.052D, -0.044D, 0.200D, -0.018D, brighten(filling, 1.16F));
			drawCuboid(0.044D, 0.186D, 0.018D, 0.080D, 0.200D, 0.052D, brighten(filling, 1.16F));
		}
	}

	void renderCakePlateFood(String itemName) {
		if (containsAny(itemName, "cupcake", "muffin")) {
			renderMuffinPlateFood(itemName);
			return;
		}

		if (itemName.contains("pavlova")) {
			float[] meringue = new float[] { 0.90F, 0.86F, 0.72F };
			float[] cream = new float[] { 0.96F, 0.92F, 0.80F };
			float[] berry = new float[] { 0.76F, 0.08F, 0.08F };

			renderSmallCookieDisc(0.000D, 0.000D, 0.170D, 0.120D, 0.064D, 0.050D,
				darken(meringue, 0.72F), meringue);
			drawCuboid(-0.120D, 0.116D, -0.078D, 0.120D, 0.148D, 0.078D, cream);
			drawCuboid(-0.062D, 0.150D, -0.032D, -0.014D, 0.178D, 0.016D, berry);
			drawCuboid(0.022D, 0.150D, 0.018D, 0.070D, 0.178D, 0.066D, berry);
			return;
		}

		if (itemName.contains("lamington")) {
			float[] chocolate = new float[] { 0.20F, 0.10F, 0.04F };
			float[] coconut = new float[] { 0.88F, 0.84F, 0.70F };

			drawCuboid(-0.150D, 0.064D, -0.105D, 0.150D, 0.126D, 0.105D, darken(chocolate, 0.62F));
			drawCuboid(-0.132D, 0.128D, -0.088D, 0.132D, 0.166D, 0.088D, chocolate);
			drawCuboid(-0.100D, 0.168D, -0.060D, -0.070D, 0.184D, -0.030D, coconut);
			drawCuboid(-0.020D, 0.168D, 0.028D, 0.010D, 0.184D, 0.058D, coconut);
			drawCuboid(0.072D, 0.168D, -0.042D, 0.104D, 0.184D, -0.012D, coconut);
			return;
		}

		float[] cake = inferFoodColor(itemName);
		float[] frosting = getCakeFrostingColor(itemName);
		float[] crust = containsAny(itemName, "cheesecake") ? new float[] { 0.48F, 0.28F, 0.12F }
			: darken(cake, 0.72F);
		float[] topping = getSweetAccentColor(itemName, cake);

		drawCuboid(-0.170D, 0.064D, -0.105D, 0.170D, 0.094D, 0.105D, crust);
		drawCuboid(-0.150D, 0.096D, -0.090D, 0.150D, 0.132D, 0.090D, cake);
		drawCuboid(-0.150D, 0.134D, -0.090D, 0.150D, 0.154D, 0.090D, frosting);
		drawCuboid(-0.132D, 0.156D, -0.074D, 0.132D, 0.186D, 0.074D,
			containsAny(itemName, "cheesecake") ? frosting : brighten(cake, 1.08F));

		if (containsAny(itemName, "redvelvet", "holidaycake", "pineapple", "chocolate", "cheesecake")) {
			drawCuboid(-0.096D, 0.188D, -0.048D, -0.052D, 0.208D, -0.010D, topping);
			drawCuboid(0.042D, 0.188D, 0.010D, 0.086D, 0.208D, 0.050D, topping);
			if (itemName.contains("holidaycake")) {
				drawCuboid(-0.015D, 0.188D, 0.036D, 0.030D, 0.208D, 0.078D, 0.16F, 0.44F, 0.12F);
			}
		}
	}

	void renderMuffinPlateFood(String itemName) {
		float[] cake = inferFoodColor(itemName);
		float[] wrapper = new float[] { 0.58F, 0.50F, 0.42F };
		float[] top = containsAny(itemName, "blueberry", "durian", "pumpkin") ? brighten(cake, 1.08F)
			: new float[] { 0.82F, 0.62F, 0.30F };
		float[] dot = getSweetAccentColor(itemName, cake);

		drawCuboid(-0.168D, 0.064D, -0.070D, -0.070D, 0.116D, 0.052D, wrapper);
		drawCuboid(-0.184D, 0.118D, -0.088D, -0.052D, 0.158D, 0.070D, top);
		drawCuboid(0.012D, 0.064D, -0.072D, 0.110D, 0.116D, 0.052D, wrapper);
		drawCuboid(-0.004D, 0.118D, -0.090D, 0.128D, 0.158D, 0.070D, top);
		drawCuboid(0.128D, 0.064D, 0.000D, 0.196D, 0.108D, 0.080D, wrapper);
		drawCuboid(0.112D, 0.110D, -0.016D, 0.212D, 0.146D, 0.096D, top);
		drawCuboid(-0.132D, 0.160D, -0.030D, -0.100D, 0.174D, 0.000D, dot);
		drawCuboid(0.048D, 0.160D, 0.010D, 0.080D, 0.174D, 0.040D, dot);
	}

	void renderBakedRollPlateFood(String itemName) {
		float[] bread = new float[] { 0.70F, 0.44F, 0.18F };
		float[] filling = getSweetAccentColor(itemName, inferFoodColor(itemName));
		float[] dark = darken(bread, 0.62F);

		if (containsAny(itemName, "cinnamonroll", "honeybun")) {
			renderSmallCookieDisc(0.000D, 0.000D, 0.152D, 0.116D, 0.064D, 0.048D, dark, bread);
			drawCuboid(-0.104D, 0.116D, -0.020D, 0.102D, 0.136D, 0.006D, filling);
			drawCuboid(-0.022D, 0.138D, -0.070D, 0.006D, 0.156D, 0.070D, filling);
			drawCuboid(-0.062D, 0.158D, 0.040D, 0.060D, 0.174D, 0.064D, filling);
			return;
		}

		if (containsAny(itemName, "jamroll", "chocolateroll")) {
			float[] rollFilling = itemName.contains("chocolate") ? new float[] { 0.18F, 0.08F, 0.03F }
				: new float[] { 0.72F, 0.08F, 0.10F };

			drawCuboid(-0.205D, 0.064D, -0.060D, 0.145D, 0.128D, 0.060D, dark);
			drawCuboid(-0.180D, 0.130D, -0.048D, 0.170D, 0.164D, 0.048D, bread);
			drawCuboid(0.140D, 0.090D, -0.052D, 0.192D, 0.152D, 0.052D, rollFilling);
			drawCuboid(0.154D, 0.108D, -0.030D, 0.204D, 0.136D, 0.030D, brighten(bread, 1.10F));
			return;
		}

		if (itemName.contains("sausage")) {
			float[] sausage = new float[] { 0.42F, 0.15F, 0.08F };
			drawCuboid(-0.205D, 0.064D, -0.060D, 0.205D, 0.106D, 0.060D, dark);
			drawCuboid(-0.186D, 0.108D, -0.046D, 0.186D, 0.142D, 0.046D, bread);
			drawCuboid(-0.170D, 0.144D, -0.024D, 0.170D, 0.164D, 0.024D, sausage);
			return;
		}

		drawCuboid(-0.190D, 0.064D, -0.085D, -0.070D, 0.118D, 0.060D, dark);
		drawCuboid(-0.172D, 0.120D, -0.070D, -0.052D, 0.150D, 0.050D, bread);
		drawCuboid(-0.032D, 0.064D, -0.070D, 0.082D, 0.118D, 0.070D, bread);
		drawCuboid(-0.012D, 0.120D, -0.050D, 0.102D, 0.150D, 0.050D, brighten(bread, 1.08F));
		drawCuboid(0.108D, 0.064D, -0.048D, 0.190D, 0.112D, 0.068D, dark);
	}

	void renderPretzelPlateFood(String itemName) {
		float[] pretzel = new float[] { 0.68F, 0.40F, 0.14F };
		float[] salt = new float[] { 0.90F, 0.86F, 0.72F };
		float[] mustard = new float[] { 0.86F, 0.62F, 0.08F };

		drawCuboid(-0.188D, 0.064D, -0.090D, -0.042D, 0.100D, -0.052D, pretzel);
		drawCuboid(-0.188D, 0.064D, 0.052D, -0.042D, 0.100D, 0.090D, pretzel);
		drawCuboid(-0.192D, 0.094D, -0.072D, -0.154D, 0.148D, 0.072D, pretzel);
		drawCuboid(-0.076D, 0.094D, -0.072D, -0.038D, 0.148D, 0.072D, pretzel);
		drawCuboid(0.020D, 0.064D, -0.086D, 0.160D, 0.100D, -0.048D, pretzel);
		drawCuboid(0.020D, 0.064D, 0.048D, 0.160D, 0.100D, 0.086D, pretzel);
		drawCuboid(0.020D, 0.094D, -0.066D, 0.058D, 0.144D, 0.066D, pretzel);
		drawCuboid(0.122D, 0.094D, -0.066D, 0.160D, 0.144D, 0.066D, pretzel);
		drawCuboid(-0.120D, 0.150D, -0.016D, -0.090D, 0.164D, 0.012D, salt);
		drawCuboid(0.082D, 0.148D, 0.022D, 0.112D, 0.162D, 0.050D, salt);
		if (itemName.contains("mustard")) {
			drawCuboid(-0.030D, 0.066D, 0.092D, 0.048D, 0.086D, 0.140D, mustard);
		}
	}

	void renderCroissantPlateFood() {
		float[] crust = new float[] { 0.74F, 0.46F, 0.18F };
		float[] pale = new float[] { 0.88F, 0.62F, 0.26F };

		drawCuboid(-0.180D, 0.064D, -0.050D, -0.080D, 0.120D, 0.058D, crust);
		drawCuboid(-0.095D, 0.086D, -0.084D, 0.088D, 0.148D, 0.084D, pale);
		drawCuboid(0.074D, 0.064D, -0.050D, 0.180D, 0.120D, 0.058D, crust);
		drawCuboid(-0.154D, 0.122D, 0.040D, -0.084D, 0.146D, 0.072D, pale);
		drawCuboid(0.078D, 0.122D, -0.072D, 0.150D, 0.146D, -0.040D, pale);
	}

	void renderBreadPlateFood(String itemName) {
		float[] bread = containsAny(itemName, "cornbread", "honeybread") ? new float[] { 0.84F, 0.58F, 0.22F }
			: containsAny(itemName, "pumpkin", "zucchini") ? inferFoodColor(itemName)
				: new float[] { 0.70F, 0.46F, 0.20F };
		float[] crust = darken(bread, 0.66F);
		float[] crumb = brighten(bread, 1.18F);
		float[] accent = containsAny(itemName, "garlic") ? new float[] { 0.18F, 0.46F, 0.12F }
			: containsAny(itemName, "raisin", "nut", "chocolate") ? new float[] { 0.20F, 0.10F, 0.04F }
				: getSweetAccentColor(itemName, bread);

		drawCuboid(-0.205D, 0.064D, -0.072D, 0.155D, 0.108D, 0.072D, crust);
		drawCuboid(-0.180D, 0.110D, -0.060D, 0.180D, 0.150D, 0.060D, bread);
		drawCuboid(0.092D, 0.152D, -0.052D, 0.190D, 0.182D, 0.052D, crumb);
		drawCuboid(-0.130D, 0.152D, -0.040D, -0.082D, 0.168D, -0.008D, accent);
		drawCuboid(-0.030D, 0.152D, 0.012D, 0.020D, 0.168D, 0.044D, accent);
		drawCuboid(0.056D, 0.152D, -0.046D, 0.104D, 0.168D, -0.014D, accent);
	}

	void renderFriedBitesPlateFood(String itemName) {
		float[] fried = containsAny(itemName, "apple") ? new float[] { 0.74F, 0.50F, 0.20F }
			: new float[] { 0.82F, 0.58F, 0.20F };
		float[] dark = darken(fried, 0.66F);
		float[] pale = containsAny(itemName, "zeppole") ? new float[] { 0.90F, 0.82F, 0.62F }
			: brighten(fried, 1.10F);

		drawCuboid(-0.170D, 0.064D, -0.084D, -0.080D, 0.120D, 0.004D, dark);
		drawCuboid(-0.154D, 0.122D, -0.066D, -0.062D, 0.146D, 0.020D, fried);
		drawCuboid(-0.032D, 0.066D, -0.102D, 0.066D, 0.126D, -0.012D, fried);
		drawCuboid(-0.012D, 0.128D, -0.084D, 0.086D, 0.152D, 0.006D, pale);
		drawCuboid(0.078D, 0.064D, 0.018D, 0.170D, 0.118D, 0.098D, dark);
		drawCuboid(0.096D, 0.120D, 0.032D, 0.186D, 0.144D, 0.112D, fried);
	}

	void renderPuddingPlateFood(String itemName) {
		if (itemName.contains("bananasplit")) {
			float[] banana = new float[] { 0.90F, 0.76F, 0.24F };
			float[] cream = new float[] { 0.92F, 0.86F, 0.72F };
			float[] cherry = new float[] { 0.74F, 0.06F, 0.08F };

			drawCuboid(-0.196D, 0.064D, -0.062D, 0.196D, 0.100D, 0.062D, banana);
			drawCuboid(-0.120D, 0.102D, -0.050D, -0.030D, 0.152D, 0.050D, cream);
			drawCuboid(0.044D, 0.102D, -0.050D, 0.134D, 0.152D, 0.050D, cream);
			drawCuboid(-0.010D, 0.154D, -0.020D, 0.030D, 0.178D, 0.020D, cherry);
			return;
		}

		float[] bowl = new float[] { 0.78F, 0.72F, 0.60F };
		float[] pudding = containsAny(itemName, "trifle", "raspberry") ? new float[] { 0.72F, 0.08F, 0.10F }
			: containsAny(itemName, "yorkshire") ? new float[] { 0.80F, 0.52F, 0.20F }
				: inferFoodColor(itemName);
		float[] cream = new float[] { 0.92F, 0.86F, 0.70F };

		drawCuboid(-0.150D, 0.064D, -0.100D, 0.150D, 0.088D, 0.100D, darken(bowl, 0.62F));
		drawCuboid(-0.175D, 0.088D, -0.120D, 0.175D, 0.122D, 0.120D, bowl);
		drawCuboid(-0.132D, 0.124D, -0.086D, 0.132D, 0.154D, 0.086D, pudding);
		drawCuboid(-0.082D, 0.156D, -0.046D, 0.082D, 0.180D, 0.046D, cream);
		if (itemName.contains("trifle")) {
			drawCuboid(-0.110D, 0.126D, -0.080D, 0.110D, 0.140D, 0.080D, cream);
			drawCuboid(-0.030D, 0.182D, -0.018D, 0.030D, 0.202D, 0.018D, pudding);
		}
	}

	void renderSquareSweetPlateFood(String itemName) {
		if (containsAny(itemName, "cobbler", "crumble", "tart")) {
			float[] crust = new float[] { 0.70F, 0.46F, 0.20F };
			float[] filling = getPieFillingColor(itemName);
			float[] crumble = new float[] { 0.84F, 0.64F, 0.30F };

			drawCuboid(-0.170D, 0.064D, -0.105D, 0.170D, 0.106D, 0.105D, crust);
			drawCuboid(-0.130D, 0.108D, -0.076D, 0.130D, 0.140D, 0.076D, filling);
			drawCuboid(-0.118D, 0.142D, -0.068D, -0.070D, 0.162D, -0.026D, crumble);
			drawCuboid(-0.010D, 0.142D, 0.020D, 0.038D, 0.162D, 0.062D, crumble);
			drawCuboid(0.070D, 0.142D, -0.044D, 0.118D, 0.162D, -0.002D, crumble);
			return;
		}

		float[] base = containsAny(itemName, "brownie", "timtam", "jaffa", "chocolate")
			? new float[] { 0.20F, 0.10F, 0.04F } : inferFoodColor(itemName);
		float[] icing = containsAny(itemName, "jaffa") ? new float[] { 0.86F, 0.36F, 0.08F }
			: containsAny(itemName, "baklava") ? new float[] { 0.90F, 0.64F, 0.18F }
				: getSweetAccentColor(itemName, base);

		drawCuboid(-0.178D, 0.064D, -0.094D, 0.178D, 0.106D, 0.094D, darken(base, 0.66F));
		drawCuboid(-0.150D, 0.108D, -0.072D, 0.150D, 0.142D, 0.072D, base);
		drawCuboid(-0.132D, 0.144D, -0.056D, 0.132D, 0.162D, 0.056D, icing);
		drawCuboid(-0.080D, 0.164D, -0.040D, -0.042D, 0.178D, -0.006D, brighten(icing, 1.12F));
		drawCuboid(0.036D, 0.164D, 0.006D, 0.074D, 0.178D, 0.040D, brighten(icing, 1.12F));
	}

	void renderRiceCakePlateFood(String itemName) {
		float[] rice = new float[] { 0.88F, 0.84F, 0.68F };
		float[] accent = itemName.contains("mochi") ? new float[] { 0.78F, 0.72F, 0.96F }
			: itemName.contains("manjuu") ? new float[] { 0.92F, 0.76F, 0.92F }
				: new float[] { 0.72F, 0.62F, 0.42F };

		renderSmallCookieDisc(-0.092D, -0.042D, 0.082D, 0.070D, 0.064D, 0.036D,
			darken(rice, 0.78F), rice);
		renderSmallCookieDisc(0.030D, 0.014D, 0.082D, 0.070D, 0.066D, 0.036D,
			darken(accent, 0.78F), accent);
		renderSmallCookieDisc(0.128D, -0.052D, 0.066D, 0.056D, 0.064D, 0.032D,
			darken(rice, 0.78F), brighten(rice, 1.08F));
	}

	void renderCandiedFruitPlateFood(String itemName) {
		float[] fruit = inferFoodColor(itemName);
		float[] sugar = new float[] { 0.92F, 0.78F, 0.36F };
		float[] stem = new float[] { 0.22F, 0.42F, 0.10F };

		drawCuboid(-0.160D, 0.064D, -0.080D, -0.075D, 0.122D, -0.006D, fruit);
		drawCuboid(-0.148D, 0.124D, -0.064D, -0.064D, 0.146D, 0.012D, sugar);
		drawCuboid(-0.020D, 0.064D, -0.090D, 0.075D, 0.126D, 0.000D, fruit);
		drawCuboid(-0.002D, 0.128D, -0.070D, 0.088D, 0.150D, 0.020D, sugar);
		drawCuboid(0.094D, 0.064D, 0.016D, 0.170D, 0.116D, 0.090D, fruit);
		drawCuboid(0.118D, 0.118D, 0.044D, 0.154D, 0.144D, 0.080D, stem);
	}

	void renderPastryFallbackFood(String itemName) {
		float[] base = inferFoodColor(itemName);
		float[] crust = containsAny(itemName, "chocolate", "brownie") ? new float[] { 0.20F, 0.10F, 0.04F }
			: new float[] { 0.67F, 0.42F, 0.18F };
		float[] accent = getSweetAccentColor(itemName, base);

		drawCuboid(-0.166D, 0.064D, -0.094D, -0.012D, 0.112D, 0.090D, crust);
		drawCuboid(-0.140D, 0.114D, -0.070D, 0.020D, 0.152D, 0.068D, base);
		drawCuboid(0.038D, 0.064D, -0.080D, 0.170D, 0.108D, 0.072D, base);
		drawCuboid(0.058D, 0.110D, -0.058D, 0.188D, 0.142D, 0.054D, brighten(base, 1.08F));
		drawCuboid(-0.070D, 0.154D, -0.028D, -0.026D, 0.174D, 0.014D, accent);
		drawCuboid(0.092D, 0.144D, 0.018D, 0.136D, 0.164D, 0.060D, accent);
	}

	void renderPastyPlateFood() {
		float[] pastry = new float[] { 0.74F, 0.50F, 0.22F };
		float[] edge = darken(pastry, 0.68F);

		drawCuboid(-0.178D, 0.064D, -0.105D, 0.120D, 0.102D, 0.105D, edge);
		drawCuboid(-0.122D, 0.104D, -0.082D, 0.164D, 0.150D, 0.082D, pastry);
		drawCuboid(-0.068D, 0.152D, -0.056D, 0.120D, 0.178D, 0.056D, brighten(pastry, 1.10F));
		drawCuboid(0.104D, 0.118D, -0.092D, 0.152D, 0.138D, 0.092D, edge);
	}

	void renderDonutRing(double centerX, double centerZ, float[] dough, float[] icing) {
		float[] dark = darken(dough, 0.68F);

		drawCuboid(centerX - 0.150D, 0.064D, centerZ - 0.092D, centerX - 0.052D, 0.118D,
			centerZ + 0.092D, dark);
		drawCuboid(centerX + 0.052D, 0.064D, centerZ - 0.092D, centerX + 0.150D, 0.118D,
			centerZ + 0.092D, dough);
		drawCuboid(centerX - 0.104D, 0.064D, centerZ - 0.138D, centerX + 0.104D, 0.118D,
			centerZ - 0.050D, dough);
		drawCuboid(centerX - 0.104D, 0.064D, centerZ + 0.050D, centerX + 0.104D, 0.118D,
			centerZ + 0.138D, dark);

		if (icing != null) {
			drawCuboid(centerX - 0.125D, 0.120D, centerZ - 0.078D, centerX - 0.045D, 0.138D,
				centerZ + 0.078D, icing);
			drawCuboid(centerX + 0.045D, 0.120D, centerZ - 0.078D, centerX + 0.125D, 0.138D,
				centerZ + 0.078D, icing);
			drawCuboid(centerX - 0.086D, 0.120D, centerZ - 0.112D, centerX + 0.086D, 0.138D,
				centerZ - 0.046D, icing);
			drawCuboid(centerX - 0.086D, 0.120D, centerZ + 0.046D, centerX + 0.086D, 0.138D,
				centerZ + 0.112D, icing);
		}
	}

	void renderSmallCookieDisc(double centerX, double centerZ, double radiusX,
			double radiusZ, double y, double height, float[] edge, float[] top) {
		drawCuboid(centerX - radiusX * 0.78D, y, centerZ - radiusZ, centerX + radiusX * 0.78D,
			y + height * 0.58D, centerZ + radiusZ, edge);
		drawCuboid(centerX - radiusX, y, centerZ - radiusZ * 0.68D, centerX + radiusX,
			y + height * 0.58D, centerZ + radiusZ * 0.68D, edge);
		drawCuboid(centerX - radiusX * 0.76D, y + height * 0.58D, centerZ - radiusZ * 0.76D,
			centerX + radiusX * 0.76D, y + height, centerZ + radiusZ * 0.76D, top);
	}

	void renderDecoratedCookieFood(float[] cookie, float[] accent) {
		float[] dark = darken(cookie, 0.62F);
		float[] light = brighten(cookie, 1.16F);

		drawCuboid(-0.140D, 0.064D, -0.108D, 0.140D, 0.092D, 0.108D, dark[0], dark[1],
			dark[2]);
		drawCuboid(-0.162D, 0.092D, -0.130D, 0.162D, 0.126D, 0.130D, cookie[0], cookie[1],
			cookie[2]);
		drawCuboid(-0.106D, 0.128D, -0.080D, -0.060D, 0.142D, -0.030D, accent[0], accent[1],
			accent[2]);
		drawCuboid(0.018D, 0.128D, -0.088D, 0.068D, 0.142D, -0.038D, light[0], light[1],
			light[2]);
		drawCuboid(0.064D, 0.128D, 0.020D, 0.112D, 0.142D, 0.068D, accent[0], accent[1],
			accent[2]);
		drawCuboid(-0.050D, 0.128D, 0.040D, -0.006D, 0.142D, 0.088D, light[0], light[1],
			light[2]);
	}

	void renderFairyBreadFood() {
		float[] crust = new float[] { 0.58F, 0.36F, 0.15F };
		float[] bread = new float[] { 0.88F, 0.82F, 0.62F };
		float[] sugar = new float[] { 0.96F, 0.92F, 0.78F };

		drawCuboid(-0.185D, 0.064D, -0.116D, 0.185D, 0.094D, 0.116D, crust[0], crust[1],
			crust[2]);
		drawCuboid(-0.158D, 0.096D, -0.092D, 0.158D, 0.134D, 0.092D, bread[0], bread[1],
			bread[2]);
		drawCuboid(-0.135D, 0.136D, -0.072D, 0.135D, 0.148D, 0.072D, sugar[0], sugar[1],
			sugar[2]);
		drawCuboid(-0.088D, 0.150D, -0.048D, -0.052D, 0.164D, -0.012D, 0.92F, 0.20F, 0.24F);
		drawCuboid(-0.020D, 0.150D, 0.018D, 0.016D, 0.164D, 0.054D, 0.18F, 0.56F, 0.20F);
		drawCuboid(0.052D, 0.150D, -0.060D, 0.088D, 0.164D, -0.024D, 0.24F, 0.36F, 0.90F);
		drawCuboid(0.076D, 0.150D, 0.026D, 0.112D, 0.164D, 0.062D, 0.94F, 0.78F, 0.18F);
	}
}
