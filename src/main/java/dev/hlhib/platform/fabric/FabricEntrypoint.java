package dev.hlhib.platform.fabric;

//? if fabric {

import dev.hlhib.Hlhib;
import dev.kikugie.fletching_table.annotation.fabric.Entrypoint;
import net.fabricmc.api.ModInitializer;

@Entrypoint("main")
public class FabricEntrypoint implements ModInitializer {

	@Override
	public void onInitialize() {
		Hlhib.onInitialize();
	}
}
//?}
