package zone.moddev.mc.iafphcaddon.client;

import zone.moddev.mc.iafphcaddon.CommonProxy;

public final class ClientProxy extends CommonProxy {
	@Override
	public void init() {
		HarvestCraftFoodRenderer.register();
	}
}
