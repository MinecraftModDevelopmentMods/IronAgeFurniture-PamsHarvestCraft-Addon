package zone.moddev.mc.iafphcaddon.client;

import java.util.IdentityHashMap;
import java.util.Map;
import java.util.List;

import org.lwjgl.opengl.GL11;

import zone.moddev.mc.iafphcaddon.FoodShape.Box;
import zone.moddev.mc.iafphcaddon.HarvestCraftDisplays;
import zone.moddev.mc.iafphcaddon.HarvestCraftDisplays.Kind;
import zone.moddev.mc.iafphcaddon.food.PreparedFoodModel;
import zone.moddev.mc.skysfurniturecore.client.render.SurfaceRenderContext;
import zone.moddev.mc.skysfurniturecore.client.render.SurfaceRenderRegistry;

import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.VertexBuffer;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.client.event.TextureStitchEvent;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

/** Prepared foods use ingredient geometry; runtime sprite colours are used only for raw produce. */
public final class HarvestCraftFoodRenderer implements SurfaceRenderRegistry.Renderer {
	private static final ResourceLocation WHITE_TEXTURE = new ResourceLocation("iafphcaddon", "blocks/food_white");
	private static final int[][] FACES = {
		{0, 1, 2, 3}, {4, 7, 6, 5}, {0, 4, 5, 1}, {3, 2, 6, 7}, {0, 3, 7, 4}, {1, 5, 6, 2}
	};
	private static final EnumFacing[] NORMALS = {
		EnumFacing.DOWN, EnumFacing.UP, EnumFacing.NORTH, EnumFacing.SOUTH, EnumFacing.WEST, EnumFacing.EAST
	};
	private static final int[] CORNER_MASKS = {0, 1, 5, 4, 2, 3, 7, 6};
	private final Map<Item, int[]> colours = new IdentityHashMap<>();

	static void register() {
		HarvestCraftFoodRenderer renderer = new HarvestCraftFoodRenderer();
		for (Item item : HarvestCraftDisplays.all().keySet()) {
			SurfaceRenderRegistry.register(item, renderer);
		}
		MinecraftForge.EVENT_BUS.register(renderer);
	}

	@SubscribeEvent
	public void stitch(TextureStitchEvent.Pre event) {
		event.getMap().registerSprite(WHITE_TEXTURE);
	}

	@SubscribeEvent
	public void stitch(TextureStitchEvent.Post event) {
		this.colours.clear();
	}

	@Override
	public void render(ItemStack stack, SurfaceRenderContext context) {
		Kind kind = HarvestCraftDisplays.all().get(stack.getItem());
		PreparedFoodModel prepared = HarvestCraftDisplays.preparedModel(stack.getItem());
		Minecraft client = Minecraft.getMinecraft();
		TextureAtlasSprite item = client.getRenderItem().getItemModelWithOverrides(stack, null, null).getParticleTexture();
		TextureAtlasSprite white = client.getTextureMapBlocks().getAtlasSprite(WHITE_TEXTURE.toString());
		int[] palette = prepared == null ? this.colours.computeIfAbsent(stack.getItem(), key -> {
			int body = bodyColour(key, item);
			return new int[] {body, brighten(body, 1.15), 0x54792D, 0xBC873F, 0xEBD7A6, body};
		}) : null;
		List<Box> boxes = prepared == null ? kind.shape.boxes : prepared.geometry;
		client.getTextureManager().bindTexture(TextureMap.LOCATION_BLOCKS_TEXTURE);
		GlStateManager.pushMatrix();
		try {
			GlStateManager.translate(context.x + context.itemX, context.y + context.blockSurfaceY, context.z + context.itemZ);
			GlStateManager.rotate(context.yaw, 0, 1, 0);
			GlStateManager.color(1, 1, 1, 1);
			drawGeometry(boxes, palette, white, false);
			drawGeometry(boxes, palette, white, true);
		} finally {
			GlStateManager.popMatrix();
		}
	}

	private static void drawGeometry(List<Box> boxes, int[] palette, TextureAtlasSprite texture, boolean transparent) {
		boolean started = false;
		boolean hadBlend = GL11.glIsEnabled(GL11.GL_BLEND);
		Tessellator tessellator = Tessellator.getInstance();
		VertexBuffer buffer = tessellator.getBuffer();
		try {
			for (Box box : boxes) {
				if ((box.alpha < 1) != transparent) continue;
				if (!started) {
					if (transparent) {
						GlStateManager.enableBlend();
						GlStateManager.blendFunc(GL11.GL_SRC_ALPHA, GL11.GL_ONE_MINUS_SRC_ALPHA);
						GlStateManager.depthMask(false);
					}
					buffer.begin(GL11.GL_QUADS, DefaultVertexFormats.POSITION_TEX_COLOR_NORMAL);
					started = true;
				}
				drawBox(buffer, box, box.literalColour ? box.colour : palette[box.colour], texture);
			}
			if (started) tessellator.draw();
		} finally {
			if (transparent && started) {
				GlStateManager.depthMask(true);
				if (!hadBlend) GlStateManager.disableBlend();
			}
		}
	}

	private static void drawBox(VertexBuffer buffer, Box box, int colour, TextureAtlasSprite texture) {
		for (int face = 0; face < FACES.length; face++) {
			int shaded = brighten(colour, face == 1 ? 1.0 : face < 2 ? 0.65 : face < 4 ? 0.85 : 0.75);
			EnumFacing normal = NORMALS[face];
			for (int corner = 0; corner < 4; corner++) {
				int mask = CORNER_MASKS[FACES[face][corner]];
				double u = corner == 0 || corner == 3 ? texture.getMinU() : texture.getMaxU();
				double v = corner < 2 ? texture.getMinV() : texture.getMaxV();
				buffer.pos(((mask & 1) == 0 ? box.x1 : box.x2) / 16,
					((mask & 2) == 0 ? box.y1 : box.y2) / 16, ((mask & 4) == 0 ? box.z1 : box.z2) / 16).tex(u, v)
					.color((shaded >> 16) & 255, (shaded >> 8) & 255, shaded & 255, (int)(box.alpha * 255))
					.normal(normal.getFrontOffsetX(), normal.getFrontOffsetY(), normal.getFrontOffsetZ()).endVertex();
			}
		}
	}

	private static int bodyColour(Item item, TextureAtlasSprite sprite) {
		String name = item.getRegistryName().getResourcePath();
		if (name.equals("caulifloweritem") || name.equals("garlicitem") || name.equals("whitemushroomitem")) return 0xE6DFC4;
		if (name.equals("cabbageitem") || name.equals("lettuceitem") || name.equals("broccoliitem")) return 0x73A13E;
		if (name.equals("onionitem")) return 0xCBA66C;
		if (name.equals("pearitem")) return 0xA5B64C;
		if (name.equals("bananaitem") || name.equals("cornitem")) return 0xEAC34B;
		if (name.equals("pineappleitem")) return 0xBCA13F;
		// A glass outline can occupy more pixels than its liquid. Use the fruit sprite for fruit drinks and preserves.
		String base = name.substring(0, name.length() - 4);
		for (String suffix : new String[] {"juice", "smoothie", "milkshake", "jelly", "yogurt"}) {
			if (!base.endsWith(suffix)) continue;
			Item fruit = Item.getByNameOrId("harvestcraft:" + base.substring(0, base.length() - suffix.length()) + "item");
			if (fruit != null) {
				sprite = Minecraft.getMinecraft().getRenderItem().getItemModelWithOverrides(new ItemStack(fruit), null, null).getParticleTexture();
			}
			break;
		}
		if (base.equals("freshmilk") || base.equals("coconutmilk") || base.equals("soymilk") || base.equals("heavycream")) return 0xE6DFC4;
		if (sprite.getFrameCount() == 0) return 0xB7A16D;

		int[] buckets = new int[12];
		long[] reds = new long[12], greens = new long[12], blues = new long[12];
		for (int pixel : sprite.getFrameTextureData(0)[0]) {
			if ((pixel >>> 24) < 128) continue;
			int r = (pixel >> 16) & 255, g = (pixel >> 8) & 255, b = pixel & 255;
			if (Math.max(r, Math.max(g, b)) < 55) continue;
			float[] hsv = java.awt.Color.RGBtoHSB(r, g, b, null);
			if (hsv[1] < 0.15F) continue;
			int index = (int)(hsv[0] * 12) % 12;
			buckets[index]++;
			reds[index] += r;
			greens[index] += g;
			blues[index] += b;
		}
		int best = 0;
		for (int i = 1; i < buckets.length; i++) if (buckets[i] > buckets[best]) best = i;
		if (buckets[best] == 0) return 0xD6C5A0;
		return ((int)(reds[best] / buckets[best]) << 16) | ((int)(greens[best] / buckets[best]) << 8)
			| (int)(blues[best] / buckets[best]);
	}

	private static int brighten(int colour, double scale) {
		int r = Math.min(255, (int)(((colour >> 16) & 255) * scale));
		int g = Math.min(255, (int)(((colour >> 8) & 255) * scale));
		int b = Math.min(255, (int)((colour & 255) * scale));
		return (r << 16) | (g << 8) | b;
	}
}
