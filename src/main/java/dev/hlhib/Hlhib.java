package dev.hlhib;

//? if < 1.21.11 {
/*import net.minecraft.resources.ResourceLocation;
*///?}
//? if >= 1.21.11 {
import net.minecraft.resources.Identifier;
//?}

public final class Hlhib {

	public static final String MOD_ID = "hlhib";
	private static HlhibConfig config;

	private Hlhib() {
	}

	public static synchronized void onInitialize() {
		if (config == null) {
			config = HlhibConfig.register();
		}
	}

	public static synchronized HlhibConfig config() {
		if (config == null) {
			onInitialize();
		}
		return config;
	}

	//? if < 1.21.11 {
	/*public static ResourceLocation id(String path) {
		return ResourceLocation.fromNamespaceAndPath(MOD_ID, path);
	}
	*///?}
	//? if >= 1.21.11 {
	public static Identifier id(String path) {
		return Identifier.fromNamespaceAndPath(MOD_ID, path);
	}
	//?}
}
