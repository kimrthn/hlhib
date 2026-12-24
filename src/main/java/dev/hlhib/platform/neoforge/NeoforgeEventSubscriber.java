package dev.hlhib.platform.neoforge;

//? if neoforge {

/*import dev.hlhib.Hlhib;
import dev.hlhib.HlhibClient;
import dev.hlhib.HudRenderer;
import net.minecraft.client.Minecraft;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.neoforged.neoforge.event.GameShuttingDownEvent;
//? if < 26.4 {
/^import net.neoforged.neoforge.client.event.RenderGuiEvent;
^///?}
//? if >= 26.4 {
import net.neoforged.neoforge.client.event.RenderHudEvent;
//?}

@EventBusSubscriber(modid = Hlhib.MOD_ID, value = Dist.CLIENT)
public class NeoforgeEventSubscriber {

	@SubscribeEvent
	public static void onClientTick(ClientTickEvent.Post event) {
		HlhibClient.tick(Minecraft.getInstance());
	}

	@SubscribeEvent
	public static void onGameShuttingDown(GameShuttingDownEvent event) {
		HlhibClient.close();
	}

	//? if < 26.4 {
	/^@SubscribeEvent
	public static void onRenderGui(RenderGuiEvent.Post event) {
		//? if < 26.1 {
		/^HudRenderer.renderLegacy(event.getGuiGraphics());
		^///?}
		//? if >= 26.1 {
		HudRenderer.renderModern(event.getGuiGraphics());
		//?}
	}
	^///?}

	//? if >= 26.4 {
	@SubscribeEvent
	public static void onRenderHud(RenderHudEvent.Post event) {
		HudRenderer.renderModern(event.getGuiGraphics());
	}
	//?}
}
*///?}
