package net.gauntrecluse.raiosmon_core;

import net.fabricmc.api.ModInitializer;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Raiosmon_Core implements ModInitializer {
	public static final String MOD_ID = "raiosmon_core";

	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		LOGGER.info("RaiosMon starting!");
	}
}