package zone.moddev.mc.iafphcaddon;

import net.minecraftforge.fml.common.Loader;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.Mod.EventHandler;
import net.minecraftforge.fml.common.SidedProxy;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;

@Mod(modid = IafPhcAddon.MODID, name = "Iron Age Furniture: Pam's HarvestCraft Add-on",
	version = "0.1.0.110021", acceptedMinecraftVersions = "[1.10.2]",
	dependencies = "required-after:skysfurniturecore@[0.1.0.110021];"
		+ "required-after:ironagefurniture@[0.5.0.110021,0.6);"
		+ "required-after:harvestcraft;after:ironagebrewing@[0.1.0.110021,0.2)")
public final class IafPhcAddon {
	public static final String MODID = "iafphcaddon";
	@SidedProxy(clientSide = "zone.moddev.mc.iafphcaddon.client.ClientProxy",
		serverSide = "zone.moddev.mc.iafphcaddon.CommonProxy")
	public static CommonProxy proxy;

	@EventHandler
	public void init(FMLInitializationEvent event) {
		HarvestCraftDisplays.register();
		proxy.init();

		if (Loader.isModLoaded("ironagebrewing")) {
			BrewingBridge.register();
		}
	}

	/** Kept out of the outer class's loading path when the brewing addon is absent. */
	private static final class BrewingBridge {
		private static void register() { HarvestCraftBrewingContributions.register(); }
	}
}
