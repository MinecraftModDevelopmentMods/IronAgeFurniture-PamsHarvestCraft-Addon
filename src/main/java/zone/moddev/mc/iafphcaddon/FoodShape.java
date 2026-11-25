package zone.moddev.mc.iafphcaddon;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import net.minecraft.util.math.AxisAlignedBB;

/** Original cuboid food shapes, in model pixels. The same extents supply interaction bounds. */
public enum FoodShape {
	FRUIT, PEAR, BERRIES, GRAPES, BANANA, PINEAPPLE, MELON, ROOT, LONG_ROOT, ONION,
	LEAVES, CABBAGE, BROCCOLI, CORN, MUSHROOM, NUTS, GRAINS, FISH, MEAT,
	BREAD, PIE, CAKE, COOKIE, BURGER, SANDWICH, PIZZA, BOWL, JAR, DRINK, MEAL;

	public final List<Box> boxes;
	public final AxisAlignedBB bounds;

	FoodShape() {
		this.boxes = Collections.unmodifiableList(create(this.name()));
		double x1 = 0, y1 = 0, z1 = 0, x2 = 0, y2 = 0, z2 = 0;
		for (Box box : this.boxes) {
			x1 = Math.min(x1, box.x1); y1 = Math.min(y1, box.y1); z1 = Math.min(z1, box.z1);
			x2 = Math.max(x2, box.x2); y2 = Math.max(y2, box.y2); z2 = Math.max(z2, box.z2);
		}
		this.bounds = new AxisAlignedBB(x1 / 16, y1 / 16, z1 / 16, x2 / 16, y2 / 16, z2 / 16);
	}

	public static final class Box {
		public final double x1, y1, z1, x2, y2, z2;
		public final int colour;
		public final boolean literalColour;
		public final float alpha;

		Box(double x1, double y1, double z1, double x2, double y2, double z2, int colour) {
			this(x1, y1, z1, x2, y2, z2, colour, 1, false);
		}

		/** A prepared food's own ingredient colour, rather than a sprite-derived palette slot. */
		public Box(double x1, double y1, double z1, double x2, double y2, double z2, int colour, float alpha) {
			this(x1, y1, z1, x2, y2, z2, colour, alpha, true);
		}

		private Box(double x1, double y1, double z1, double x2, double y2, double z2,
				int colour, float alpha, boolean literalColour) {
			this.x1 = x1; this.y1 = y1; this.z1 = z1;
			this.x2 = x2; this.y2 = y2; this.z2 = z2;
			this.colour = colour;
			this.alpha = alpha;
			this.literalColour = literalColour;
		}
	}

	private static void box(List<Box> boxes, double x, double y, double z, double w, double h, double d, int colour) {
		boxes.add(new Box(x - w / 2, y, z - d / 2, x + w / 2, y + h, z + d / 2, colour));
	}

	private static void round(List<Box> boxes, double x, double y, double z, double w, double h, double d, int colour) {
		box(boxes, x, y, z, w * 0.65, h, d * 0.8, colour);
		box(boxes, x, y + h * 0.18, z, w, h * 0.64, d * 0.65, colour);
		box(boxes, x, y + h * 0.18, z, w * 0.8, h * 0.64, d, colour);
	}

	private static List<Box> create(String shape) {
		List<Box> b = new ArrayList<>();
		switch (shape) {
		case "FRUIT": case "PEAR": case "ONION":
			round(b, 0, 0, 0, 5.2, 4.8, 5.2, 0);
			if (shape.equals("PEAR")) round(b, 0, 3.6, 0, 3.0, 2.0, 3.0, 0);
			box(b, 0, shape.equals("PEAR") ? 5.5 : 4.6, 0, 0.5, 1.0, 0.5, 3);
			box(b, 1.0, shape.equals("PEAR") ? 5.7 : 4.8, 0, 2.0, 0.35, 1.0, 2);
			break;
		case "ROOT":
			round(b, 0, 0, 0, 5.5, 3.5, 4.8, 0);
			box(b, 0, 3.0, 0, 0.5, 0.75, 0.5, 2);
			break;
		case "BERRIES": case "GRAPES": case "NUTS": case "GRAINS":
			int pieces = shape.equals("GRAINS") ? 12 : shape.equals("GRAPES") ? 7 : 5;
			double size = shape.equals("GRAINS") ? 0.9 : shape.equals("NUTS") ? 1.7 : 2.1;
			for (int i = 0; i < pieces; i++) {
				double x = ((i % 3) - 1) * size * 0.78;
				double z = ((i / 3) % 2 - 0.5) * size;
				round(b, x, i >= 6 ? size * 0.65 : 0, z, size, size * 0.8, size * 1.15, i % 3 == 0 ? 1 : 0);
			}
			break;
		case "LONG_ROOT": case "BANANA": case "CORN":
			round(b, 0, 0, 0, 2.7, 2.4, 8.8, 0);
			box(b, shape.equals("BANANA") ? 0.5 : 0, 0.5, -4.7, 1.5, 1.2, 1.8, 1);
			box(b, 0, 0.6, 4.6, 1.5, 0.6, 1.3, 2);
			if (shape.equals("CORN")) {
				for (int i = 0; i < 5; i++) box(b, 0, 2.1, -3.2 + i * 1.5, 2.0, 0.4, 0.6, 1);
			}
			break;
		case "PINEAPPLE":
			round(b, 0, 0, 0, 5.0, 5.0, 5.0, 0);
			box(b, 0, 4.8, 0, 1.5, 2.2, 4.2, 2);
			box(b, 0, 5.1, 0, 4.0, 1.2, 1.4, 2);
			break;
		case "MELON": case "CABBAGE":
			round(b, 0, 0, 0, 7.0, 5.5, 6.5, 0);
			box(b, -2.3, 1.2, 0, 0.5, 3.0, 5.3, 1);
			box(b, 2.3, 1.2, 0, 0.5, 3.0, 5.3, 1);
			break;
		case "BROCCOLI":
			box(b, 0, 0, 0, 1.8, 2.3, 1.8, 2);
			for (int i = 0; i < 3; i++) round(b, (i - 1) * 1.4, 1.7, i == 1 ? 1 : -0.5, 3.0, 2.7, 3.0, 0);
			break;
		case "LEAVES":
			for (int i = 0; i < 3; i++) {
				box(b, (i - 1) * 0.8, 0, 1.0, 0.35, 0.4, 7.5, 2);
				round(b, (i - 1) * 1.2, 0.25 + i * 0.2, -1.5, 2.2, 0.6, 4.3, 0);
			}
			break;
		case "MUSHROOM":
			box(b, 0, 0, 0, 1.4, 2.6, 1.4, 4);
			round(b, 0, 2.1, 0, 4.8, 2.0, 4.8, 0);
			break;
		case "FISH":
			round(b, 0, 0, 0, 3.6, 2.0, 8.0, 0);
			box(b, 0, 0.4, 4.5, 3.8, 0.8, 1.5, 1);
			box(b, 1.75, 1.1, -2.7, 0.25, 0.45, 0.45, 3);
			break;
		case "MEAT":
			round(b, 0, 0, 0, 7.0, 2.3, 5.0, 0);
			box(b, 0.5, 2.15, 0, 1.5, 0.2, 2.5, 4);
			break;
		case "BREAD":
			round(b, 0, 0, 0, 5.0, 4.4, 8.5, 3);
			for (int i = 0; i < 3; i++) box(b, 0, 4.0, (i - 1) * 2.2, 3.0, 0.5, 0.45, 4);
			break;
		case "COOKIE":
			round(b, 0, 0, 0, 6.2, 0.9, 6.2, 3);
			for (int i = 0; i < 4; i++) box(b, i % 2 == 0 ? -1 : 1, 0.85, i < 2 ? -1 : 1, 0.75, 0.2, 0.75, 0);
			break;
		case "BURGER": case "SANDWICH":
			round(b, 0, 0, 0, 6.2, 1.2, 6.2, 3);
			box(b, 0, 1.2, 0, 6.0, 0.6, 6.0, 2);
			box(b, 0, 1.8, 0, 5.7, 1.0, 5.7, 0);
			box(b, 0, 2.8, 0, 6.1, 0.3, 6.1, 4);
			round(b, 0, 3.1, 0, 6.2, shape.equals("BURGER") ? 2.0 : 1.0, 6.2, 3);
			break;
		case "DRINK": case "JAR":
			round(b, 0, 0, 0, 3.5, 4.8, 3.5, 0);
			box(b, -1.7, 0.7, -0.8, 0.2, 3.2, 0.3, 4);
			if (shape.equals("DRINK")) {
				box(b, -1.5, 4.8, 0, 0.2, 0.3, 3.2, 4);
				box(b, 1.5, 4.8, 0, 0.2, 0.3, 3.2, 4);
				box(b, 0, 4.8, -1.5, 2.8, 0.3, 0.2, 4);
				box(b, 0, 4.8, 1.5, 2.8, 0.3, 0.2, 4);
				box(b, 0.7, 5.2, 0, 0.4, 2.1, 0.4, 4);
			} else {
				box(b, 0, 4.8, 0, 3.1, 0.5, 3.1, 4);
				box(b, 0, 1.7, -1.78, 2.3, 1.7, 0.15, 5);
			}
			break;
		case "BOWL":
			round(b, 0, 0, 0, 5.2, 1.4, 5.2, 3);
			round(b, 0, 1.4, 0, 7.0, 1.6, 6.5, 3);
			box(b, 0, 2.9, 0, 5.6, 0.15, 5.1, 5);
			break;
		case "PIE": case "CAKE": case "PIZZA": case "MEAL":
			round(b, 0, 0, 0, 8.0, 0.5, 7.5, 4);
			double height = shape.equals("CAKE") ? 3.4 : shape.equals("PIE") ? 1.8 : 0.9;
			round(b, 0, 0.5, 0, 7.0, height, 6.5, shape.equals("CAKE") ? 0 : 3);
			box(b, 0, 0.5 + height, 0, 5.6, 0.3, 5.3, 5);
			if (shape.equals("PIE")) {
				for (int i = 0; i < 3; i++) box(b, (i - 1) * 1.5, height + 0.85, 0, 0.5, 0.25, 5.5, 3);
			}
			break;
		default:
			throw new IllegalArgumentException(shape);
		}
		return b;
	}
}
