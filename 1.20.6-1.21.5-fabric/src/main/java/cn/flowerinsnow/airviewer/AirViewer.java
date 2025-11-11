package cn.flowerinsnow.airviewer;

import net.fabricmc.api.ClientModInitializer;

import net.fabricmc.fabric.api.blockrenderlayer.v1.BlockRenderLayerMap;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.block.Blocks;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.text.MutableText;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import org.lwjgl.glfw.GLFW;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class AirViewer implements ClientModInitializer {
	public static final String MOD_ID = "air-viewer";

	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	private static final KeyBinding TOGGLE_SHOW_BARRIERS = new KeyBinding("air-viewer.key-binding.toggle-show-barriers", GLFW.GLFW_KEY_B, "air-viewer.key-binding.category");

	public static boolean showBarriersEnable = false;

	@Override
	public void onInitializeClient() {
		BlockRenderLayerMap.INSTANCE.putBlock(Blocks.BARRIER, RenderLayer.getCutout());
		KeyBindingHelper.registerKeyBinding(TOGGLE_SHOW_BARRIERS);
		ClientTickEvents.END_CLIENT_TICK.register(client -> {
			while (TOGGLE_SHOW_BARRIERS.wasPressed()) {
				showBarriersEnable = !showBarriersEnable;
				if (showBarriersEnable) {
					MinecraftClient.getInstance().inGameHud.getChatHud().addMessage(prefix().append(Text.translatable("air-viewer.show-barriers.enable").withColor(Formatting.AQUA.getColorValue())));
				} else {
					MinecraftClient.getInstance().inGameHud.getChatHud().addMessage(prefix().append(Text.translatable("air-viewer.show-barriers.disable").withColor(Formatting.GOLD.getColorValue())));
				}
			}
		});
	}

	private MutableText prefix() {
		return Text.literal("[").withColor(Formatting.GRAY.getColorValue())
				.append(Text.literal("!").withColor(Formatting.AQUA.getColorValue()))
				.append(Text.literal("]").withColor(Formatting.GRAY.getColorValue()));
	}
}