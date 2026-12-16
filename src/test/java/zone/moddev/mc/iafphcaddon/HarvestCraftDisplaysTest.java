package zone.moddev.mc.iafphcaddon;

import org.junit.Test;
import static org.junit.Assert.*;

import zone.moddev.mc.iafphcaddon.HarvestCraftDisplays.Kind;
import zone.moddev.mc.skysfurniturecore.api.surface.ShelfLayout;
import zone.moddev.mc.iafphcaddon.food.PreparedFoodModel;

import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.AxisAlignedBB;

public class HarvestCraftDisplaysTest {
	@Test
	public void produceAndPreparedFoodHaveDifferentStorageContracts() {
		assertEquals(Kind.PEAR, HarvestCraftDisplays.classify("pearitem", true));
		assertEquals(Kind.LONG_ROOT, HarvestCraftDisplays.classify("parsnipitem", true));
		assertEquals(Kind.GRAIN, HarvestCraftDisplays.classify("cornseeditem", false));
		assertEquals(Kind.BREAD, HarvestCraftDisplays.classify("banananutbreaditem", true));
		assertEquals(Kind.PIE, HarvestCraftDisplays.classify("applepieitem", true));
		assertEquals(Kind.CAKE, HarvestCraftDisplays.classify("carrotcakeitem", false));
		assertEquals(Kind.CAKE, HarvestCraftDisplays.classify("cheesecake", false));
		assertEquals(Kind.CAKE, HarvestCraftDisplays.classify("cherrycheesecake", false));
		assertEquals(Kind.CAKE, HarvestCraftDisplays.classify("pavlovaitem", false));
		assertEquals(Kind.CAKE, HarvestCraftDisplays.classify("lamingtonitem", false));
		assertEquals(Kind.DRINK, HarvestCraftDisplays.classify("freshmilkitem", false));
		assertEquals(Kind.DRINK, HarvestCraftDisplays.classify("bubblywateritem", false));
		assertEquals(Kind.JAR, HarvestCraftDisplays.classify("soysauceitem", false));
		assertEquals(Kind.MEAL, HarvestCraftDisplays.classify("butteritem", false));
		assertEquals(Kind.GRAIN, HarvestCraftDisplays.classify("toastedsesameseedsitem", false));
		assertEquals(Kind.DRINK, HarvestCraftDisplays.classify("grapejuiceitem", true));
		assertEquals(Kind.MEAL, HarvestCraftDisplays.classify("fishandchipsitem", true));
		assertNull(HarvestCraftDisplays.classify("cuttingboarditem", false));
		assertNull(HarvestCraftDisplays.classify("hardenedleatherbootsitem", false));
		assertNull(HarvestCraftDisplays.classify("cabbage_stage3", false));

		for (Kind kind : Kind.values()) {
			assertEquals(kind.bulkCapacity > 0, kind.descriptor.acceptsProduceTray());
			assertTrue(kind.descriptor.getShelfLayout() != ShelfLayout.NONE);
		}
	}

	@Test
	public void preparedFoodsHaveIngredientGeometryAndAppropriateCapacities() {
		String[] names = {"cheesecake", "cheesecakeitem", "cherrycheesecakeitem", "redvelvetcakeitem", "pavlovaitem", "lamingtonitem",
			"blueberrymuffinitem", "brownieitem", "frosteddonutitem", "pancakesitem", "wafflesitem",
			"sundayroastitem", "pizzaitem", "chickennoodlesoupitem", "applepieitem", "cheeseburgeritem",
			"burritoitem", "spagettiitem", "futomakiitem", "pineappleupsidedowncakeitem", "plainyogurtitem",
			"cherryjellyitem", "grapejuiceitem", "cinnamonrollitem", "croissantitem", "softpretzelitem",
			"vanillaitem", "pastaitem", "noodlesitem", "butteritem", "bubblywateritem", "soysauceitem",
			"hoisinsauceitem", "sweetandsoursauceitem", "hotsauceitem", "royaljellyitem"};
		java.util.Set<String> silhouettes = new java.util.HashSet<>();
		for (String name : names) {
			PreparedFoodModel model = PreparedFoodModel.create(name, HarvestCraftDisplays.classify(name, true));
			assertNotNull(name, model);
			assertFalse(name, model.geometry.isEmpty());
			AxisAlignedBB bounds = model.descriptor.getBounds(EnumFacing.NORTH);
			StringBuilder silhouette = new StringBuilder();
			for (FoodShape.Box box : model.geometry) {
				assertTrue(box.literalColour);
				assertTrue(box.y1 >= 0 && box.y2 <= bounds.maxY * 16 + 1E-10);
				silhouette.append(box.x1).append(',').append(box.y1).append(',').append(box.z1)
					.append(',').append(box.x2).append(',').append(box.y2).append(',').append(box.z2).append(';');
			}
			silhouettes.add(silhouette.toString());
			ShelfLayout layout = model.descriptor.getShelfLayout();
			for (int index = 0; index < layout.getCapacity(); index++) {
				AxisAlignedBB fitted = layout.place(index, model.descriptor).bounds;
				assertTrue(name, fitted.minX >= -0.44 && fitted.maxX <= 0.44);
				assertTrue(name, fitted.minZ >= -0.25 && fitted.maxZ <= 0.25);
				assertTrue(name, fitted.minY >= 0 && fitted.maxY <= 0.43);
				for (int other = 0; other < index; other++) {
					assertFalse(name, fitted.intersectsWith(layout.place(other, model.descriptor).bounds));
				}
			}
		}
		assertTrue("Prepared foods collapsed into too few silhouettes", silhouettes.size() >= 17);
		assertEquals(2, model("cheesecakeitem").descriptor.getShelfLayout().getCapacity());
		assertEquals(6, model("blueberrymuffinitem").descriptor.getShelfLayout().getCapacity());
		assertEquals(4, model("brownieitem").descriptor.getShelfLayout().getCapacity());
		assertEquals(6, model("frosteddonutitem").descriptor.getShelfLayout().getCapacity());
		assertEquals(1, model("sundayroastitem").descriptor.getShelfLayout().getCapacity());
		for (String dessert : new String[] {"brownieitem", "cinnamonrollitem"}) {
			for (FoodShape.Box box : model(dessert).geometry) {
				int r = (box.colour >> 16) & 255, g = (box.colour >> 8) & 255, b = box.colour & 255;
				assertFalse("Savoury herb garnish on " + dessert, g > r * 1.2 && g > b * 1.2);
			}
		}
	}

	private static PreparedFoodModel model(String name) {
		return PreparedFoodModel.create(name, HarvestCraftDisplays.classify(name, true));
	}

	@Test
	public void knownPantryFoodsDoNotFallBackToAnUnidentifiedMeal() {
		String[] names = ("beansandrice boiledegg broccolindip candiedwalnuts caramel cheese chilichocolate "
			+ "chocolatecaramelfudge chocolatecherry chocolatestrawberry chocovoxels coconutcream coleslaw "
			+ "cottoncandy creamedcorn custard dhal extremechili firmtofu friedrice gherkin gravy guacamole "
			+ "hummus kimchi mangochutney marzipan museli mushroomrisotto nutella pickles rawtofabbit rawtofacon "
			+ "rawtofeak rawtofeeg rawtofenison rawtoficken rawtofurkey rawtofutton refriedbeans salsa "
			+ "saltedsunflowerseeds scrambledegg silkentofu turkishdelight vegemite vindaloo").split(" ");
		String fallback = geometryKey(model("unidentifiedfooditem"));
		for (String name : names) {
			PreparedFoodModel model = model(name + "item");
			assertNotNull(name, model);
			assertNotEquals(name, fallback, geometryKey(model));
			ShelfLayout layout = model.descriptor.getShelfLayout();
			for (int index = 0; index < layout.getCapacity(); index++) {
				AxisAlignedBB bounds = layout.place(index, model.descriptor).bounds;
				assertTrue(name, bounds.minX >= -0.44 && bounds.maxX <= 0.44
					&& bounds.minZ >= -0.25 && bounds.maxZ <= 0.25 && bounds.maxY <= 0.43);
			}
		}
	}

	private static String geometryKey(PreparedFoodModel model) {
		StringBuilder result = new StringBuilder();
		for (FoodShape.Box box : model.geometry) {
			result.append(box.x1).append(',').append(box.y1).append(',').append(box.z1)
				.append(',').append(box.x2).append(',').append(box.y2).append(',').append(box.z2).append(';');
		}
		return result.toString();
	}

	@Test
	public void everyLayoutFitsBothShelfLevelsAndUsesItsActualGeometry() {
		for (Kind kind : Kind.values()) {
			AxisAlignedBB model = kind.descriptor.getBounds(EnumFacing.NORTH);
			for (FoodShape.Box box : kind.shape.boxes) {
				assertTrue(box.x1 >= model.minX * 16 && box.x2 <= model.maxX * 16);
				assertTrue(box.y1 >= 0 && box.y2 <= model.maxY * 16);
				assertTrue(box.z1 >= model.minZ * 16 && box.z2 <= model.maxZ * 16);
			}
			for (int slot = 0; slot < kind.layout.getCapacity(); slot++) {
				AxisAlignedBB bounds = kind.layout.place(slot, kind.descriptor).bounds;
				assertTrue(kind + " exceeds shelf width", bounds.minX >= -0.44 && bounds.maxX <= 0.44);
				assertTrue(kind + " exceeds shelf depth", bounds.minZ >= -0.25 && bounds.maxZ <= 0.25);
				assertTrue(kind + " exceeds shelf clearance", bounds.minY >= 0 && bounds.maxY <= 0.43);
			}
		}
	}
}
