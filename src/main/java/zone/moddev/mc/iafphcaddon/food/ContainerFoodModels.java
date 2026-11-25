package zone.moddev.mc.iafphcaddon.food;

import java.util.List;

import zone.moddev.mc.iafphcaddon.FoodShape.Box;

/** Filled bowls, glasses, mugs and preserve jars adapted from the v1.0 donor. */
final class ContainerFoodModels extends FoodModelBuilder {
	ContainerFoodModels(List<Box> boxes) {
		super(boxes);
	}

	void renderHarvestCraftBowl(String itemName) {
		if (isCreamDessertBowlName(itemName)) {
			renderHarvestCraftYogurtCup(itemName);
			return;
		}

		float[] ceramic = new float[] { 0.78F, 0.75F, 0.68F };
		float[] rim = darken(ceramic, 0.82F);
		float[] shadow = darken(ceramic, 0.48F);
		float[] food = inferFoodColor(itemName);
		float[] accent = getFoodAccentColor(itemName, food);

		drawCuboid(-0.170D, 0.000D, -0.142D, 0.170D, 0.024D, 0.142D, shadow[0], shadow[1],
			shadow[2]);
		drawCuboid(-0.205D, 0.024D, -0.170D, 0.205D, 0.054D, 0.170D, darken(ceramic, 0.90F)[0],
			darken(ceramic, 0.90F)[1], darken(ceramic, 0.90F)[2]);
		drawCuboid(-0.248D, 0.054D, -0.212D, -0.194D, 0.142D, 0.212D, ceramic[0], ceramic[1],
			ceramic[2]);
		drawCuboid(0.194D, 0.054D, -0.212D, 0.248D, 0.142D, 0.212D, ceramic[0], ceramic[1],
			ceramic[2]);
		drawCuboid(-0.248D, 0.054D, -0.212D, 0.248D, 0.142D, -0.158D, ceramic[0], ceramic[1],
			ceramic[2]);
		drawCuboid(-0.248D, 0.054D, 0.158D, 0.248D, 0.142D, 0.212D, ceramic[0], ceramic[1],
			ceramic[2]);
		drawCuboid(-0.290D, 0.142D, -0.244D, 0.290D, 0.172D, -0.190D, rim[0], rim[1], rim[2]);
		drawCuboid(-0.290D, 0.142D, 0.190D, 0.290D, 0.172D, 0.244D, rim[0], rim[1], rim[2]);
		drawCuboid(-0.290D, 0.142D, -0.244D, -0.224D, 0.172D, 0.244D, rim[0], rim[1], rim[2]);
		drawCuboid(0.224D, 0.142D, -0.244D, 0.290D, 0.172D, 0.244D, rim[0], rim[1], rim[2]);
		drawCuboid(-0.182D, 0.132D, -0.144D, 0.182D, 0.154D, 0.144D, darken(food, 0.86F)[0],
			darken(food, 0.86F)[1], darken(food, 0.86F)[2]);
		drawCuboid(-0.148D, 0.154D, -0.108D, 0.090D, 0.178D, 0.100D, food[0], food[1], food[2]);
		drawCuboid(0.030D, 0.156D, -0.090D, 0.148D, 0.180D, 0.015D, brighten(food, 1.08F)[0],
			brighten(food, 1.08F)[1], brighten(food, 1.08F)[2]);
		drawCuboid(-0.116D, 0.180D, -0.022D, -0.050D, 0.198D, 0.030D, accent[0], accent[1],
			accent[2]);
		drawCuboid(0.056D, 0.182D, 0.038D, 0.120D, 0.200D, 0.090D, accent[0], accent[1],
			accent[2]);
		drawCuboid(-0.018D, 0.182D, -0.082D, 0.045D, 0.198D, -0.038D, accent[0], accent[1],
			accent[2]);
	}

	void renderHarvestCraftYogurtCup(String itemName) {
		float[] ceramic = new float[] { 0.78F, 0.75F, 0.68F };
		float[] rim = darken(ceramic, 0.78F);
		float[] yogurt = containsAny(itemName, "chocolate", "mocha")
			? new float[] { 0.46F, 0.28F, 0.13F }
			: new float[] { 0.90F, 0.84F, 0.66F };
		float[] accent = getCreamDessertAccentColor(itemName);

		drawCuboid(-0.118D, 0.000D, -0.108D, 0.118D, 0.022D, 0.108D, darken(ceramic, 0.48F)[0],
			darken(ceramic, 0.48F)[1], darken(ceramic, 0.48F)[2]);
		drawCuboid(-0.145D, 0.022D, -0.135D, -0.105D, 0.184D, 0.135D, ceramic[0], ceramic[1],
			ceramic[2]);
		drawCuboid(0.105D, 0.022D, -0.135D, 0.145D, 0.184D, 0.135D, ceramic[0], ceramic[1],
			ceramic[2]);
		drawCuboid(-0.145D, 0.022D, -0.135D, 0.145D, 0.184D, -0.095D, ceramic[0], ceramic[1],
			ceramic[2]);
		drawCuboid(-0.145D, 0.022D, 0.095D, 0.145D, 0.184D, 0.135D, ceramic[0], ceramic[1],
			ceramic[2]);
		drawCuboid(-0.166D, 0.184D, -0.154D, 0.166D, 0.214D, -0.106D, rim[0], rim[1], rim[2]);
		drawCuboid(-0.166D, 0.184D, 0.106D, 0.166D, 0.214D, 0.154D, rim[0], rim[1], rim[2]);
		drawCuboid(-0.166D, 0.184D, -0.154D, -0.118D, 0.214D, 0.154D, rim[0], rim[1], rim[2]);
		drawCuboid(0.118D, 0.184D, -0.154D, 0.166D, 0.214D, 0.154D, rim[0], rim[1], rim[2]);
		drawCuboid(-0.098D, 0.184D, -0.084D, 0.098D, 0.206D, 0.084D, yogurt[0], yogurt[1],
			yogurt[2]);
		drawCuboid(-0.090D, 0.208D, -0.020D, 0.032D, 0.224D, 0.020D, accent[0], accent[1],
			accent[2]);
		drawCuboid(-0.018D, 0.210D, -0.076D, 0.024D, 0.226D, 0.070D, accent[0], accent[1],
			accent[2]);
		drawCuboid(0.046D, 0.208D, -0.004D, 0.090D, 0.226D, 0.052D, brighten(yogurt, 1.08F)[0],
			brighten(yogurt, 1.08F)[1], brighten(yogurt, 1.08F)[2]);
	}

	void renderHarvestCraftDrink(String itemName) {
		if (itemName.contains("ironbrew")) {
			renderIronBrewDrink();
			return;
		}

		boolean mug = containsAny(itemName, "coffee", "teaitem", "hotchocolate", "cocoa");
		float[] liquid = inferDrinkColor(itemName);
		float[] glass = new float[] { 0.86F, 0.95F, 1.00F };
		float[] rim = new float[] { 0.68F, 0.72F, 0.74F };

		if (mug) {
			float[] ceramic = new float[] { 0.80F, 0.77F, 0.68F };
			float[] ceramicRim = darken(ceramic, 0.72F);

			drawCuboid(-0.110D, 0.000D, -0.105D, 0.110D, 0.026D, 0.105D, ceramicRim[0],
				ceramicRim[1], ceramicRim[2]);
			drawCuboid(-0.125D, 0.026D, -0.125D, -0.095D, 0.235D, 0.125D, ceramic[0],
				ceramic[1], ceramic[2]);
			drawCuboid(0.095D, 0.026D, -0.125D, 0.125D, 0.235D, 0.125D, ceramic[0],
				ceramic[1], ceramic[2]);
			drawCuboid(-0.125D, 0.026D, -0.125D, 0.125D, 0.235D, -0.095D, ceramic[0],
				ceramic[1], ceramic[2]);
			drawCuboid(-0.125D, 0.026D, 0.095D, 0.125D, 0.235D, 0.125D, ceramic[0],
				ceramic[1], ceramic[2]);
			drawCuboid(-0.085D, 0.204D, -0.085D, 0.085D, 0.224D, 0.085D, liquid[0],
				liquid[1], liquid[2]);
			drawCuboid(-0.138D, 0.235D, -0.138D, 0.138D, 0.260D, 0.138D, ceramicRim[0],
				ceramicRim[1], ceramicRim[2]);
			drawCuboid(0.108D, 0.085D, -0.026D, 0.172D, 0.205D, 0.026D, ceramic[0],
				ceramic[1], ceramic[2]);
			drawCuboid(0.146D, 0.075D, -0.026D, 0.196D, 0.110D, 0.026D, ceramic[0],
				ceramic[1], ceramic[2]);
			drawCuboid(0.146D, 0.180D, -0.026D, 0.196D, 0.215D, 0.026D, ceramic[0],
				ceramic[1], ceramic[2]);
		} else if (isBottleDrinkShapeName(itemName)) {
			float[] liquidHighlight = brighten(liquid, 1.12F);

			drawCuboid(-0.070D, 0.026D, -0.066D, 0.070D, 0.202D, 0.066D, liquid[0], liquid[1],
				liquid[2]);
			drawCuboid(-0.052D, 0.202D, -0.050D, 0.052D, 0.246D, 0.050D, liquidHighlight[0],
				liquidHighlight[1], liquidHighlight[2]);
			drawCuboid(-0.024D, 0.246D, -0.022D, 0.024D, 0.318D, 0.022D, liquidHighlight[0],
				liquidHighlight[1], liquidHighlight[2]);
			drawCuboid(-0.085D, 0.000D, -0.080D, 0.085D, 0.030D, 0.080D, rim[0], rim[1],
				rim[2], 0.62F);
			drawCuboid(-0.094D, 0.030D, -0.089D, -0.074D, 0.210D, 0.089D, glass[0],
				glass[1], glass[2], 0.34F);
			drawCuboid(0.074D, 0.030D, -0.089D, 0.094D, 0.210D, 0.089D, glass[0], glass[1],
				glass[2], 0.34F);
			drawCuboid(-0.094D, 0.030D, -0.089D, 0.094D, 0.210D, -0.069D, glass[0],
				glass[1], glass[2], 0.34F);
			drawCuboid(-0.094D, 0.030D, 0.069D, 0.094D, 0.210D, 0.089D, glass[0], glass[1],
				glass[2], 0.34F);
			drawCuboid(-0.078D, 0.210D, -0.074D, 0.078D, 0.250D, 0.074D, glass[0],
				glass[1], glass[2], 0.30F);
			drawCuboid(-0.042D, 0.248D, -0.040D, 0.042D, 0.330D, 0.040D, glass[0],
				glass[1], glass[2], 0.36F);
			drawCuboid(-0.052D, 0.330D, -0.050D, 0.052D, 0.356D, 0.050D, rim[0], rim[1],
				rim[2], 0.64F);
			drawCuboid(-0.087D, 0.062D, -0.091D, -0.076D, 0.174D, -0.080D, 1.0F, 1.0F,
				0.95F, 0.42F);
		} else {
			drawCuboid(-0.085D, 0.026D, -0.080D, 0.085D, 0.190D, 0.080D, liquid[0],
				liquid[1], liquid[2]);
			drawCuboid(-0.074D, 0.190D, -0.070D, 0.074D, 0.208D, 0.070D,
				brighten(liquid, 1.10F)[0], brighten(liquid, 1.10F)[1],
				brighten(liquid, 1.10F)[2]);
			drawCuboid(-0.110D, 0.000D, -0.105D, 0.110D, 0.026D, 0.105D, rim[0], rim[1],
				rim[2], 0.60F);
			drawCuboid(-0.125D, 0.205D, -0.120D, 0.125D, 0.232D, 0.120D, rim[0], rim[1],
				rim[2], 0.58F);
			drawCuboid(-0.130D, 0.026D, -0.130D, -0.108D, 0.232D, 0.130D, glass[0],
				glass[1], glass[2], 0.32F);
			drawCuboid(0.108D, 0.026D, -0.130D, 0.130D, 0.232D, 0.130D, glass[0],
				glass[1], glass[2], 0.32F);
			drawCuboid(-0.130D, 0.026D, -0.130D, 0.130D, 0.232D, -0.108D, glass[0],
				glass[1], glass[2], 0.32F);
			drawCuboid(-0.130D, 0.026D, 0.108D, 0.130D, 0.232D, 0.130D, glass[0],
				glass[1], glass[2], 0.32F);
			drawCuboid(-0.122D, 0.064D, -0.126D, -0.110D, 0.178D, -0.114D, 1.0F, 1.0F,
				0.95F, 0.40F);
			drawCuboid(0.020D, 0.220D, 0.008D, 0.037D, 0.360D, 0.025D, 0.86F, 0.86F, 0.82F);
		}
	}

	void renderIronBrewDrink() {
		float[] iron = new float[] { 0.55F, 0.55F, 0.52F };
		float[] darkIron = new float[] { 0.30F, 0.31F, 0.32F };
		float[] brightIron = new float[] { 0.70F, 0.70F, 0.66F };
		float[] brew = new float[] { 0.86F, 0.38F, 0.04F };
		float[] glow = new float[] { 0.96F, 0.72F, 0.12F };
		float[] red = new float[] { 0.62F, 0.08F, 0.04F };

		drawCuboid(-0.120D, 0.000D, -0.112D, 0.120D, 0.026D, 0.112D, darkIron[0], darkIron[1],
			darkIron[2]);
		drawCuboid(-0.136D, 0.026D, -0.130D, -0.096D, 0.222D, 0.130D, iron[0], iron[1],
			iron[2]);
		drawCuboid(0.096D, 0.026D, -0.130D, 0.136D, 0.222D, 0.130D, iron[0], iron[1],
			iron[2]);
		drawCuboid(-0.136D, 0.026D, -0.130D, 0.136D, 0.222D, -0.090D, iron[0], iron[1],
			iron[2]);
		drawCuboid(-0.136D, 0.026D, 0.090D, 0.136D, 0.222D, 0.130D, iron[0], iron[1],
			iron[2]);
		drawCuboid(-0.092D, 0.188D, -0.082D, 0.092D, 0.216D, 0.082D, brew[0], brew[1],
			brew[2]);
		drawCuboid(-0.048D, 0.218D, -0.052D, 0.038D, 0.238D, 0.020D, glow[0], glow[1],
			glow[2]);
		drawCuboid(0.025D, 0.220D, 0.010D, 0.082D, 0.240D, 0.058D, red[0], red[1], red[2]);
		drawCuboid(-0.152D, 0.222D, -0.148D, 0.152D, 0.252D, 0.148D, darkIron[0], darkIron[1],
			darkIron[2]);
		drawCuboid(-0.118D, 0.252D, -0.112D, 0.118D, 0.274D, 0.112D, brightIron[0],
			brightIron[1], brightIron[2]);
		drawCuboid(0.122D, 0.078D, -0.034D, 0.190D, 0.202D, 0.034D, brightIron[0],
			brightIron[1], brightIron[2]);
		drawCuboid(0.172D, 0.066D, -0.030D, 0.222D, 0.112D, 0.030D, brightIron[0],
			brightIron[1], brightIron[2]);
		drawCuboid(0.172D, 0.168D, -0.030D, 0.222D, 0.214D, 0.030D, brightIron[0],
			brightIron[1], brightIron[2]);
		drawCuboid(-0.110D, 0.056D, -0.134D, -0.072D, 0.180D, -0.128D, brightIron[0],
			brightIron[1], brightIron[2]);
	}

	void renderHarvestCraftJar(String itemName) {
		float[] contents = inferFoodColor(itemName);
		float[] contentsTop = brighten(contents, 1.12F);
		float[] glass = new float[] { 0.86F, 0.95F, 1.00F };
		float[] rim = new float[] { 0.64F, 0.70F, 0.76F };
		float[] lid = containsAny(itemName, "honey", "royaljelly")
			? new float[] { 0.78F, 0.62F, 0.22F }
			: new float[] { 0.64F, 0.66F, 0.70F };
		float[] lidDark = darken(lid, 0.82F);
		float[] label = new float[] { 0.84F, 0.78F, 0.58F };

		drawCuboid(-0.070D, 0.030D, -0.064D, 0.070D, 0.154D, 0.064D, contents[0],
			contents[1], contents[2]);
		drawCuboid(-0.060D, 0.154D, -0.054D, 0.060D, 0.170D, 0.054D, contentsTop[0],
			contentsTop[1], contentsTop[2]);
		drawCuboid(-0.086D, 0.000D, -0.080D, 0.086D, 0.030D, 0.080D, rim[0], rim[1], rim[2],
			0.56F);
		drawCuboid(-0.090D, 0.030D, -0.084D, -0.072D, 0.172D, 0.084D, glass[0], glass[1],
			glass[2], 0.34F);
		drawCuboid(0.072D, 0.030D, -0.084D, 0.090D, 0.172D, 0.084D, glass[0], glass[1],
			glass[2], 0.34F);
		drawCuboid(-0.090D, 0.030D, -0.084D, 0.090D, 0.172D, -0.066D, glass[0], glass[1],
			glass[2], 0.34F);
		drawCuboid(-0.090D, 0.030D, 0.066D, 0.090D, 0.172D, 0.084D, glass[0], glass[1],
			glass[2], 0.34F);
		drawCuboid(-0.088D, 0.170D, -0.080D, 0.088D, 0.190D, 0.080D, rim[0], rim[1], rim[2],
			0.50F);
		drawCuboid(-0.082D, 0.060D, -0.086D, -0.071D, 0.136D, -0.075D, 1.0F, 1.0F, 0.95F,
			0.42F);

		drawCuboid(-0.058D, 0.076D, -0.088D, 0.058D, 0.126D, -0.081D, label[0], label[1],
			label[2]);
		drawCuboid(-0.078D, 0.190D, -0.070D, 0.078D, 0.214D, 0.070D, lid[0], lid[1], lid[2]);
		drawCuboid(-0.094D, 0.212D, -0.084D, 0.094D, 0.236D, 0.084D, lidDark[0],
			lidDark[1], lidDark[2]);
	}

	void renderHarvestCraftSnackBowl(String itemName) {
		float[] ceramic = new float[] { 0.78F, 0.75F, 0.68F };
		float[] rim = darken(ceramic, 0.80F);
		float[] snack = inferFoodColor(itemName);
		float[] darkSnack = darken(snack, 0.72F);
		float[] accent = getFoodAccentColor(itemName, snack);

		drawCuboid(-0.190D, 0.000D, -0.140D, 0.190D, 0.026D, 0.140D, darken(ceramic, 0.46F)[0],
			darken(ceramic, 0.46F)[1], darken(ceramic, 0.46F)[2]);
		drawCuboid(-0.225D, 0.026D, -0.170D, 0.225D, 0.062D, 0.170D, ceramic[0], ceramic[1],
			ceramic[2]);
		drawCuboid(-0.255D, 0.062D, -0.195D, 0.255D, 0.088D, 0.195D, rim[0], rim[1], rim[2]);
		drawCuboid(-0.190D, 0.088D, -0.140D, 0.190D, 0.102D, 0.140D, darkSnack[0],
			darkSnack[1], darkSnack[2]);
		drawCuboid(-0.145D, 0.104D, -0.080D, -0.075D, 0.132D, -0.015D, snack[0], snack[1],
			snack[2]);
		drawCuboid(-0.042D, 0.106D, -0.102D, 0.030D, 0.132D, -0.040D, snack[0], snack[1],
			snack[2]);
		drawCuboid(0.058D, 0.104D, -0.065D, 0.136D, 0.132D, 0.000D, snack[0], snack[1],
			snack[2]);
		drawCuboid(-0.108D, 0.106D, 0.030D, -0.030D, 0.134D, 0.095D, accent[0], accent[1],
			accent[2]);
		drawCuboid(0.020D, 0.108D, 0.020D, 0.100D, 0.136D, 0.090D, darkSnack[0],
			darkSnack[1], darkSnack[2]);
	}
}
