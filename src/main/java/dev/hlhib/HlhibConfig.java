package dev.hlhib;

import me.fzzyhmstrs.fzzy_config.api.ConfigApiJava;
import me.fzzyhmstrs.fzzy_config.api.RegisterType;
import me.fzzyhmstrs.fzzy_config.config.Config;

public class HlhibConfig extends Config {

	public String timeFormat = "hr:mm:ss";
	public float scale = 1.0f;
	public CounterMode counterMode = CounterMode.SESSION;

	public HlhibConfig() {
		super(Hlhib.id("config"));
	}

	public static HlhibConfig register() {
		return ConfigApiJava.registerAndLoadConfig(HlhibConfig::new, RegisterType.CLIENT);
	}
}
