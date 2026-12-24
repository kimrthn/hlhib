package dev.hlhib.platform.fabric;

//? if fabric {

import dev.hlhib.HlhibClient;
import dev.kikugie.fletching_table.annotation.fabric.Entrypoint;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.Minecraft;

@Entrypoint("client")
public class FabricClientEntrypoint implements ClientModInitializer {

	@Override
	public void onInitializeClient() {
		Minecraft minecraft = Minecraft.getInstance();
		HlhibClient.initialize(minecraft);
		ClientTickEvents.END_CLIENT_TICK.register(HlhibClient::tick);
		ClientLifecycleEvents.CLIENT_STOPPING.register(client -> HlhibClient.close());
		FabricHud.register();
	}
}
//?}
