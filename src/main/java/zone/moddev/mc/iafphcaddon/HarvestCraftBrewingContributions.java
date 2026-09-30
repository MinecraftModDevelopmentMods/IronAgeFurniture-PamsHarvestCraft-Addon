package zone.moddev.mc.iafphcaddon;

import zone.moddev.mc.ironagebrewing.api.BarrelFluidCompat;
import zone.moddev.mc.ironagebrewing.api.BrewingContributionRegistry;
import zone.moddev.mc.ironagebrewing.api.BrewingContributionRegistry.Input;
import zone.moddev.mc.ironagebrewing.api.FoudreBrewingRegistry;

import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;

/** Loaded only when IAB is present; contributions precede IAB post-init finalisation. */
final class HarvestCraftBrewingContributions {
	private static final int WASH_BREW_TICKS = 36_000;
	private HarvestCraftBrewingContributions() { }

	static void register() {
		add("ale_grains", "barley");
		add("grains", "barley", "rye", "oats");
		add("rye", "rye");
		add("oats", "oats");
		add("honey", "honey", "honeycomb");
		add("potatoes", "sweetpotato");
		add("rice", "rice");
		add("corn", "corn");
		add("coffee", "coffeebean");
		add("beet", "beet");
		add("parsnip", "parsnip");
		add("turnip", "turnip");
		add("rutabaga", "rutabaga");
		add("chili", "chilipepper");
		add("mead_spices", "cinnamon", "nutmeg", "ginger", "spiceleaf");
		add("tepache_spices", "cinnamon", "ginger");
		String[] fruits = { "grape", "pear", "peach", "persimmon", "raspberry", "blueberry",
			"blackberry", "strawberry", "cranberry", "cherry", "plum", "apricot", "mango",
			"pineapple", "banana", "date", "fig", "grapefruit", "pomegranate", "papaya",
			"starfruit", "gooseberry", "orange", "lemon", "lime", "kiwi", "dragonfruit",
			"durian", "rhubarb", "cantaloupe" };
		for (String fruit : fruits) add("fruit." + fruit, fruit);
		add("fruit.cactus_fruit", "cactusfruit");
		add("infusion.peppermint", "peppermint");
		add("infusion.coconut", "coconut");
		add("infusion.vanilla", "vanillabean");
		add("infusion.almonds", "almond");
		add("infusion.walnuts", "walnut");
		add("infusion.nocino_spices", "cinnamon", "nutmeg");
		add("infusion.ginger", "ginger");
		add("infusion.maple", "maplesyrup");
		add("infusion.tea", "tealeaf");
		add("infusion.dairy", "freshmilk", "heavycream");
		add("infusion.nutmeg", "nutmeg");

		water("gin_mash_harvestcraft_barley_spice_ginger", "Gin Mash",
			FoudreBrewingRegistry.ginMash, phc("barley", 48), phc("spiceleaf", 8), phc("ginger", 8));
		water("gin_mash_harvestcraft_barley_tea_citrus", "Gin Mash",
			FoudreBrewingRegistry.ginMash, phc("barley", 48), phc("tealeaf", 8), phc("lemon", 8));
		water("gin_mash_harvestcraft_potato_spice_lime", "Gin Mash",
			FoudreBrewingRegistry.ginMash, vanilla("potato", 48), phc("spiceleaf", 8), phc("lime", 8));
		water("rum_wash_harvestcraft_spiced", "Spiced Rum Wash",
			FoudreBrewingRegistry.spicedRumWash, vanilla("sugar", 48), phc("cinnamon", 8), phc("nutmeg", 8));
		water("rum_wash_harvestcraft_coconut", "Coconut Rum Wash",
			FoudreBrewingRegistry.coconutRumWash, vanilla("sugar", 48), phc("coconut", 16));
		water("rum_wash_harvestcraft_pineapple", "Pineapple Rum Wash",
			FoudreBrewingRegistry.pineappleRumWash, vanilla("sugar", 48), phc("pineapple", 16));
		water("rum_wash_harvestcraft_vanilla", "Vanilla Rum Wash",
			FoudreBrewingRegistry.vanillaRumWash, vanilla("sugar", 48), phc("vanillabean", 8));
		water("rum_wash_harvestcraft_citrus_lemon_lime", "Citrus Rum Wash",
			FoudreBrewingRegistry.citrusRumWash, vanilla("sugar", 48), phc("lemon", 8), phc("lime", 8));
		water("rum_wash_harvestcraft_citrus_orange", "Citrus Rum Wash",
			FoudreBrewingRegistry.citrusRumWash, vanilla("sugar", 48), phc("orange", 16));
		water("rum_wash_harvestcraft_citrus_grapefruit", "Citrus Rum Wash",
			FoudreBrewingRegistry.citrusRumWash, vanilla("sugar", 48), phc("grapefruit", 16));
		water("rum_wash_harvestcraft_maple", "Maple Rum Wash",
			FoudreBrewingRegistry.mapleRumWash, vanilla("sugar", 48), phc("maplesyrup", 8));
		water("rum_wash_harvestcraft_ginger", "Ginger Rum Wash",
			FoudreBrewingRegistry.gingerRumWash, vanilla("sugar", 48), phc("ginger", 8));
		water("sugar_wash_maple", "Sugar Wash", FoudreBrewingRegistry.sugarWash,
			phc("maplesyrup", 32));

		Item milk = Item.getByNameOrId("harvestcraft:freshmilkitem");
		if (milk != null) {
			BarrelFluidCompat.registerSupplementalMilkItem(milk);
			BrewingContributionRegistry.registerContainerRemainder(milk, new ItemStack(Items.BUCKET));
		}
		Item cream = Item.getByNameOrId("harvestcraft:heavycreamitem");
		if (cream != null) BrewingContributionRegistry.registerContainerRemainder(cream, null);
	}

	private static void add(String group, String... items) {
		for (String name : items) BrewingContributionRegistry.registerIngredient(group,
			"harvestcraft:" + name + "item", 0);
	}
	private static Input phc(String name, int count) { return new Input("harvestcraft:" + name + "item", 0, count); }
	private static Input vanilla(String name, int count) { return new Input("minecraft:" + name, 0, count); }
	private static void water(String id, String name, net.minecraftforge.fluids.Fluid output, Input... inputs) {
		BrewingContributionRegistry.registerWaterRecipe(id, name, output, WASH_BREW_TICKS, inputs);
	}
}
