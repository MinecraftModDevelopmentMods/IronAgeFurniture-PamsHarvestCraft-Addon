package zone.moddev.mc.iafphcaddon;

import zone.moddev.mc.skysfurniturecore.api.surface.SurfaceContentRegistry;
import zone.moddev.mc.skysfurniturecore.api.surface.SurfaceSetting.Category;

import net.minecraft.item.Item;
import net.minecraftforge.fml.common.FMLLog;
import net.minecraftforge.fml.common.Loader;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.Mod.EventHandler;
import net.minecraftforge.fml.common.SidedProxy;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;

@Mod(modid = IafPhcAddon.MODID, name = "Iron Age Furniture: Pam's HarvestCraft Add-on",
	version = "0.1.0.110021", acceptedMinecraftVersions = "[1.10.2]",
	dependencies = "required-after:ironagefurniture@[0.5.0.110021,0.6);required-after:harvestcraft;after:ironagebrewing")
public final class IafPhcAddon {
	public static final String MODID = "iafphcaddon";
	@SidedProxy(clientSide = "zone.moddev.mc.iafphcaddon.client.ClientProxy",
		serverSide = "zone.moddev.mc.iafphcaddon.CommonProxy")
	public static CommonProxy proxy;

	@EventHandler public void init(FMLInitializationEvent event) {
		registerSurfaceFood("applepieitem", Category.MEAL, 0.42D, 0.20D);
		registerSurfaceFood("carrotcakeitem", Category.MEAL, 0.42D, 0.20D);
		registerSurfaceFood("cheeseburgeritem", Category.MEAL, 0.38D, 0.24D);
		registerSurfaceFood("applejuiceitem", Category.BOTTLE, 0.20D, 0.55D);
		registerSurfaceFood("grapejuiceitem", Category.BOTTLE, 0.20D, 0.55D);
		proxy.init();
		if (Loader.isModLoaded("ironagebrewing")) BrewingBridge.register();
	}

	private static void registerSurfaceFood(String name, Category category, double width, double height) {
		Item item = Item.getByNameOrId("harvestcraft:" + name);
		if (item == null) {
			FMLLog.warning("[iafphcaddon] HarvestCraft item %s is unavailable; surface display skipped", name);
			return;
		}
		SurfaceContentRegistry.register(item,
			stack -> new SurfaceContentRegistry.Descriptor(category, width, height));
	}

	/** Kept out of the outer class's loading path when the brewing addon is absent. */
	private static final class BrewingBridge {
		private static void register() { HarvestCraftBrewingContributions.register(); }
	}
}
