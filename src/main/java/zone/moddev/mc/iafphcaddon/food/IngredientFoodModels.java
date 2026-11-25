package zone.moddev.mc.iafphcaddon.food;

import java.util.List;

import zone.moddev.mc.iafphcaddon.FoodShape.Box;

/** Individual pantry foods which do not represent a complete plated meal. */
final class IngredientFoodModels extends FoodModelBuilder {
	IngredientFoodModels(List<Box> boxes) {
		super(boxes);
	}

	void egg() {
		float[] white = new float[] {0.94F, 0.90F, 0.77F};
		drawCuboid(-0.085, 0, -0.065, 0.085, 0.085, 0.065, white);
		drawCuboid(-0.07, 0.085, -0.055, 0.07, 0.125, 0.055, white);
		drawCuboid(-0.04, 0.125, -0.035, 0.04, 0.135, 0.035, new float[] {0.94F, 0.67F, 0.12F});
	}

	void cheese() {
		float[] cheese = new float[] {0.94F, 0.74F, 0.22F};
		for (int i = 0; i < 4; i++) {
			double width = 0.25 - i * 0.045;
			drawCuboid(-width / 2, 0, -0.12 + i * 0.055, width / 2, 0.12, -0.065 + i * 0.055, cheese);
		}
		float[] hole = new float[] {0.66F, 0.43F, 0.10F};
		drawCuboid(-0.065, 0.12, -0.09, -0.04, 0.124, -0.065, hole);
		drawCuboid(0.025, 0.12, -0.03, 0.05, 0.124, -0.005, hole);
	}

	void tofu(String name) {
		float[] tofu = new float[] {0.88F, 0.83F, 0.68F};
		float[] edge = darken(tofu, 0.85F);
		if (name.contains("tofacon")) {
			for (int i = 0; i < 3; i++) {
				drawCuboid(-0.12 + i * 0.08, 0, -0.13, -0.065 + i * 0.08, 0.035, 0.13, edge);
				drawCuboid(-0.105 + i * 0.08, 0.035, -0.11, -0.085 + i * 0.08, 0.045, 0.11, tofu);
			}
			return;
		}
		drawCuboid(-0.12, 0, -0.105, 0.12, name.contains("silken") ? 0.095 : 0.13, 0.105, tofu);
		double y = name.contains("silken") ? 0.095 : 0.13;
		drawCuboid(-0.121, 0, -0.106, 0.121, 0.018, 0.106, edge);
		drawCuboid(-0.008, y, -0.09, 0.008, y + 0.004, 0.09, edge);
	}

	void butter() {
		drawCuboid(-0.16, 0, -0.10, 0.16, 0.015, 0.10, new float[] {0.88F, 0.85F, 0.75F});
		drawCuboid(-0.13, 0.015, -0.075, 0.13, 0.09, 0.075, new float[] {0.94F, 0.81F, 0.33F});
		drawCuboid(-0.08, 0.09, -0.065, -0.06, 0.098, 0.065, new float[] {0.76F, 0.63F, 0.24F});
	}

	void pickle() {
		float[] skin = new float[] {0.25F, 0.40F, 0.10F};
		drawCuboid(-0.055, 0, -0.15, 0.055, 0.085, 0.15, skin);
		drawCuboid(-0.04, 0.085, -0.12, 0.04, 0.11, 0.12, brighten(skin, 1.15F));
		for (int i = 0; i < 4; i++) {
			double z = -0.105 + i * 0.065;
			drawCuboid(-0.02, 0.11, z, 0.005, 0.125, z + 0.02, brighten(skin, 1.4F));
		}
	}

	void chocolateFruit(String name) {
		float[] fruit = new float[] {0.76F, 0.055F, 0.075F};
		float[] chocolate = new float[] {0.23F, 0.105F, 0.045F};
		drawCuboid(-0.065, 0, -0.065, 0.065, 0.10, 0.065, chocolate);
		drawCuboid(-0.08, 0.035, -0.05, 0.08, 0.10, 0.05, chocolate);
		drawCuboid(-0.055, 0.10, -0.05, 0.055, 0.145, 0.05, fruit);
		if (name.contains("strawberry")) {
			drawCuboid(-0.07, 0.145, -0.015, 0.07, 0.16, 0.015, new float[] {0.22F, 0.49F, 0.12F});
		} else {
			drawCuboid(-0.008, 0.145, -0.008, 0.008, 0.19, 0.008, new float[] {0.34F, 0.23F, 0.10F});
		}
	}

	void cottonCandy() {
		float[] pink = new float[] {0.96F, 0.62F, 0.75F};
		drawCuboid(-0.012, 0, -0.17, 0.012, 0.025, 0.17, new float[] {0.82F, 0.72F, 0.51F});
		drawCuboid(-0.09, 0.025, -0.13, 0.09, 0.15, 0.03, pink);
		drawCuboid(-0.12, 0.05, -0.10, 0.12, 0.12, 0.01, brighten(pink, 1.05F));
		drawCuboid(-0.065, 0.15, -0.10, 0.065, 0.185, 0.01, pink);
	}

	void scrambledEggs() {
		renderPlateBase();
		float[] egg = new float[] {0.95F, 0.77F, 0.26F};
		for (int i = 0; i < 8; i++) {
			double x = -0.13 + (i % 4) * 0.07;
			double z = -0.065 + (i / 4) * 0.09;
			drawCuboid(x, 0.063, z, x + 0.085, 0.10 + (i % 3) * 0.014, z + 0.07,
				i % 2 == 0 ? egg : brighten(egg, 1.10F));
		}
	}
}
