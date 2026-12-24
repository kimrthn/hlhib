package dev.hlhib;

import java.nio.file.Files;
import java.nio.file.Path;

public final class HlhibLogicTest {

	public static void main(String[] args) throws Exception {
		testFormat();
		testTimer();
		testPrecision();
	}

	private static void testFormat() {
		check(TimeFormat.format("hr:mm:ss", 3_661_000).equals("1:01:01"), "hour format");
		check(TimeFormat.format("mm:ss", 61_000).equals("01:01"), "minute format");
		check(TimeFormat.format("minutes", 0).equals("0:00:00"), "invalid format fallback");
	}

	private static void testTimer() throws Exception {
		Path directory = Files.createTempDirectory("hlhib-test");
		Path storageFile = directory.resolve("worlds.properties");
		long[] now = {0};
		WorldTimer timer = new WorldTimer(storageFile, () -> now[0]);
		timer.tick("world-a", true, CounterMode.TOTAL);
		now[0] = 5_000_000_000L;
		timer.tick("world-a", true, CounterMode.TOTAL);
		check(timer.elapsedMillis() == 5000, "total accumulation");
		timer.tick(null, false, CounterMode.TOTAL);
		timer.tick("world-a", true, CounterMode.TOTAL);
		check(timer.elapsedMillis() == 5000, "total restoration");
		now[0] = 10_000_000_000L;
		timer.tick("world-a", true, CounterMode.TOTAL);
		timer.close();
		WorldTimer reopened = new WorldTimer(storageFile, () -> now[0]);
		reopened.tick("world-a", true, CounterMode.TOTAL);
		check(reopened.elapsedMillis() == 10000, "saved total restoration");
		reopened.tick("world-b", true, CounterMode.TOTAL);
		now[0] = 12_000_000_000L;
		reopened.tick("world-b", true, CounterMode.TOTAL);
		check(reopened.elapsedMillis() == 2000, "second world accumulation");
		reopened.tick("world-a", true, CounterMode.TOTAL);
		check(reopened.elapsedMillis() == 10000, "world totals stay separate");
		reopened.tick("world-a", true, CounterMode.SESSION);
		check(reopened.elapsedMillis() == 0, "session reset");
		reopened.close();
	}

	private static void testPrecision() throws Exception {
		Path storageFile = Files.createTempDirectory("hlhib-precision-test").resolve("worlds.properties");
		long[] now = {0};
		WorldTimer timer = new WorldTimer(storageFile, () -> now[0]);
		timer.tick("world", true, CounterMode.TOTAL);
		for (int i = 0; i < 3; i++) {
			now[0] += 400_000L;
			timer.tick("world", true, CounterMode.TOTAL);
		}
		check(timer.elapsedMillis() == 1, "sub-millisecond accumulation");
		timer.close();
	}

	private static void check(boolean condition, String message) {
		if (!condition) {
			throw new AssertionError(message);
		}
	}
}
