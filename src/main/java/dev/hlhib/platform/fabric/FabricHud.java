package dev.hlhib.platform.fabric;

//? if fabric {

import dev.hlhib.Hlhib;
import dev.hlhib.HudRenderer;
//? if < 26.1 {
/*import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
*///?}
//? if >= 26.1 {
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
//?}

public final class FabricHud {

	private FabricHud() {
	}

	public static void register() {
		//? if < 26.1 {
		/*HudRenderCallback.EVENT.register((graphics, delta) -> HudRenderer.renderLegacy(graphics));
		*///?}
		//? if >= 26.1 && < 26.4 {
		/*HudElementRegistry.addLast(Hlhib.id("hud"), (graphics, delta) -> HudRenderer.renderModern(graphics));
		*///?}
		//? if >= 26.4 {
		HudElementRegistry.addLast(Hlhib.id("hud"), graphics -> HudRenderer.renderModern(graphics));
		//?}
	}
}
//?}
