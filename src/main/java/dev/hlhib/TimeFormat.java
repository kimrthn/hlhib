package dev.hlhib;

import java.util.Locale;

//zamnı format haline getir
public final class TimeFormat {

	private static final String DEFAULT_PATTERN = "hr:mm:ss";

	private TimeFormat() {
	}

	public static boolean isValid(String pattern) {
		return pattern != null && (pattern.contains("hr") || pattern.contains("mm") || pattern.contains("ss"));
	}

	public static String format(String pattern, long elapsedMillis) {
		String actualPattern = isValid(pattern) ? pattern : DEFAULT_PATTERN;
		long totalSeconds = Math.max(0, elapsedMillis) / 1000;
		long hours = totalSeconds / 3600;
		long minutes = totalSeconds / 60 % 60;
		long seconds = totalSeconds % 60;
		return actualPattern
			.replace("hr", Long.toString(hours)) // saat
			.replace("mm", String.format(Locale.ROOT, "%02d", minutes)) //dakka
			.replace("ss", String.format(Locale.ROOT, "%02d", seconds)); //saniye
	}
}
