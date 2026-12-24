package dev.hlhib;

import net.minecraft.client.Minecraft;
//? if < 26.1 {
/*import net.minecraft.client.gui.GuiGraphics;
*///?}
//? if >= 26.1 {
import net.minecraft.client.gui.GuiGraphicsExtractor;
//?}

public final class HudRenderer {

	private HudRenderer() {
	}

	//? if < 26.1 {
	/*public static void renderLegacy(GuiGraphics graphics) {
		String text = HlhibClient.text();
		float scale = HlhibClient.scale();
		Minecraft minecraft = Minecraft.getInstance();
		int x = (int) ((graphics.guiWidth() - 4) / scale) - minecraft.font.width(text);
		int y = (int) (4 / scale);
		//? if < 1.21.6 {
		/^graphics.pose().pushPose();
		graphics.pose().scale(scale, scale, 1.0f);
		^///?}
		//? if >= 1.21.6 {
		graphics.pose().pushMatrix();
		graphics.pose().scale(scale, scale);
		//?}
		graphics.drawString(minecraft.font, text, x, y, 0xFFFFFFFF, true);
		//? if < 1.21.6 {
		/^graphics.pose().popPose();
		^///?}
		//? if >= 1.21.6 {
		graphics.pose().popMatrix();
		//?}
	}
	*///?}

	//? if >= 26.1 {
	public static void renderModern(GuiGraphicsExtractor graphics) {
		String text = HlhibClient.text();
		float scale = HlhibClient.scale();
		Minecraft minecraft = Minecraft.getInstance();
		int x = (int) ((graphics.guiWidth() - 4) / scale) - minecraft.font.width(text);
		int y = (int) (4 / scale);
		graphics.pose().pushMatrix();
		graphics.pose().scale(scale, scale);
		graphics.text(minecraft.font, text, x, y, 0xFFFFFFFF, true);
		graphics.pose().popMatrix();
	}
	//?}
}
