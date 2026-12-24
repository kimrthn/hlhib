package dev.hlhib;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Objects;
import java.util.Properties;
import java.util.function.LongSupplier;
import java.util.logging.Level;
import java.util.logging.Logger;

public final class WorldTimer {

	private static final Logger LOGGER = Logger.getLogger(WorldTimer.class.getName());
	private static final long SAVE_INTERVAL_NANOS = 30_000_000_000L;

	private final Path storageFile;
	private final LongSupplier nanoClock;
	private final Properties totals = new Properties();
	private String worldKey;
	private CounterMode mode = CounterMode.SESSION;
	private long elapsedNanos;
	private long lastTickNanos;
	private long lastSaveNanos;
	private boolean wasActive;

	public WorldTimer(Path storageFile) {
		this(storageFile, System::nanoTime);
	}

	public WorldTimer(Path storageFile, LongSupplier nanoClock) {
		this.storageFile = storageFile;
		this.nanoClock = nanoClock;
		readTotals();
	}

	public synchronized void tick(String worldKey, boolean active, CounterMode mode) {
		long now = nanoClock.getAsLong();
		CounterMode actualMode = mode == null ? CounterMode.SESSION : mode;
		boolean currentActive = active && worldKey != null;
		if (!Objects.equals(this.worldKey, worldKey)) {
			accumulate(now);
			save();
			this.worldKey = worldKey;
			this.mode = actualMode;
			this.elapsedNanos = worldKey != null && actualMode == CounterMode.TOTAL ? readTotal(worldKey) : 0;
			this.lastSaveNanos = now;
			this.wasActive = currentActive;
			return;
		}
		accumulate(now);
		if (this.mode != actualMode) {
			changeMode(worldKey, actualMode);
			this.lastSaveNanos = now;
		} else if (currentActive && this.mode == CounterMode.TOTAL && now - lastSaveNanos >= SAVE_INTERVAL_NANOS) {
			save();
		}
		this.wasActive = currentActive;
	}

	//nanosaniye üzerinden saycam
	public synchronized long elapsedMillis() {
		return elapsedNanos / 1_000_000L;
	}

	public synchronized void close() {
		save();
		wasActive = false;
	}

	private void accumulate(long now) {
		if (wasActive && worldKey != null) {
			elapsedNanos += Math.max(0, now - lastTickNanos);
		}
		lastTickNanos = now;
	}

	private void changeMode(String worldKey, CounterMode newMode) {
		if (worldKey == null) {
			this.mode = newMode;
			elapsedNanos = 0;
			return;
		}
		if (this.mode == CounterMode.TOTAL) {
			save();
		}
		if (newMode == CounterMode.TOTAL) {
			if (this.mode == CounterMode.SESSION) {
				elapsedNanos += readTotal(worldKey);
			}
			this.mode = newMode;
			save();
		} else {
			this.mode = newMode;
			elapsedNanos = 0;
		}
	}

	private long readTotal(String worldKey) {
		try {
			return Long.parseLong(totals.getProperty(worldKey, "0"));
		} catch (NumberFormatException exception) {
			return 0;
		}
	}

	private void readTotals() {
		if (!Files.exists(storageFile)) {
			return;
		}
		try (InputStream input = Files.newInputStream(storageFile)) {
			totals.load(input);
		} catch (IOException | IllegalArgumentException exception) {
			LOGGER.log(Level.WARNING, "Dünya totali kaydedemedim. Neden bilmiyom", exception);
		}
	}

	private void save() {
		if (worldKey == null || mode != CounterMode.TOTAL) {
			return;
		}
		totals.setProperty(worldKey, Long.toString(elapsedNanos));
		try {
			Files.createDirectories(storageFile.toAbsolutePath().getParent());
			try (OutputStream output = Files.newOutputStream(storageFile)) {
				totals.store(output, null);
			}
			lastSaveNanos = nanoClock.getAsLong();
		} catch (IOException exception) {
			LOGGER.log(Level.WARNING, "Dünya totali kaydedemedim. Neden bilmiyom", exception);
		}
	}
}
