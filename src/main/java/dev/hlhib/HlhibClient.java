package dev.hlhib;

import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.client.server.IntegratedServer;
import net.minecraft.world.level.storage.LevelResource;

import java.net.InetSocketAddress;
import java.net.SocketAddress;
import java.nio.file.Path;

public final class HlhibClient {

	private static volatile WorldTimer timer;
	private static boolean shutdownHookAdded;

	private HlhibClient() {
	}

	public static synchronized void initialize(Minecraft minecraft) {
		if (timer != null) {
			return;
		}
		Path storageFile = minecraft.gameDirectory.toPath()
			.resolve("config")
			.resolve("hlhib")
			.resolve("worlds.properties");
		timer = new WorldTimer(storageFile);
		if (!shutdownHookAdded) {
			Runtime.getRuntime().addShutdownHook(new Thread(HlhibClient::close, "hlhib-shutdown"));
			shutdownHookAdded = true;
		}
	}

	public static void tick(Minecraft minecraft) {
		WorldTimer current = timer;
		if (current == null) {
			initialize(minecraft);
			current = timer;
		}
		String worldKey = worldKey(minecraft);
		boolean active = worldKey != null && minecraft.level != null && !minecraft.isPaused();
		current.tick(worldKey, active, Hlhib.config().counterMode);
	}

	public static String text() {
		long elapsedMillis = timer == null ? 0 : timer.elapsedMillis();
		return TimeFormat.format(Hlhib.config().timeFormat, elapsedMillis);
	}

	public static float scale() {
		float scale = Hlhib.config().scale;
		if (!Float.isFinite(scale)) {
			return 1.0f;
		}
		return Math.max(0.25f, Math.min(4.0f, scale));
	}

	public static synchronized void close() {
		if (timer != null) {
			timer.close();
		}
	}

	private static String worldKey(Minecraft minecraft) {
		if (minecraft.level == null) {
			return null;
		}
		IntegratedServer server = minecraft.getSingleplayerServer();
		if (server != null) {
			return "singleplayer:" + server.getWorldPath(LevelResource.ROOT).toAbsolutePath().normalize();
		}
		ClientPacketListener listener = minecraft.getConnection();
		if (listener != null) {
			SocketAddress address = listener.getConnection().getRemoteAddress();
			if (address instanceof InetSocketAddress inetAddress) {
				return "multiplayer:" + inetAddress.getHostString() + ":" + inetAddress.getPort();
			}
			if (address != null) {
				return "multiplayer:" + address;
			}
		}
		return null;
	}
}
