package zone.moddev.mc.iafphcaddon.client;

import zone.moddev.mc.iafphcaddon.CommonProxy;
import zone.moddev.mc.skysfurniturecore.client.render.SurfaceRenderContext;
import zone.moddev.mc.skysfurniturecore.client.render.SurfaceRenderRegistry;

import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;

/** Uses HarvestCraft's own item sprites; this addon ships no HarvestCraft artwork. */
public final class ClientProxy extends CommonProxy {
	@Override public void init() {
		registerMeal("applepieitem");
		registerMeal("carrotcakeitem");
		registerMeal("cheeseburgeritem");
	}

	private static void registerMeal(String name) {
		Item item = Item.getByNameOrId("harvestcraft:" + name);
		if (item != null) SurfaceRenderRegistry.register(item, ClientProxy::renderMeal);
	}

	private static void renderMeal(ItemStack stack, SurfaceRenderContext context) {
		GlStateManager.pushMatrix();
		GlStateManager.translate(context.x + context.itemX, context.y + context.itemY,
			context.z + context.itemZ);
		GlStateManager.rotate(context.yaw, 0F, 1F, 0F);
		GlStateManager.rotate(90F, 1F, 0F, 0F);
		GlStateManager.scale(0.58F, 0.58F, 0.58F);
		Minecraft.getMinecraft().getRenderItem().renderItem(stack, ItemCameraTransforms.TransformType.FIXED);
		GlStateManager.popMatrix();
	}
}
