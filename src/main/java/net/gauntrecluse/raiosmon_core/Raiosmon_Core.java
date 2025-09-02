package net.gauntrecluse.raiosmon_core;

import net.fabricmc.api.ModInitializer;

import net.fabricmc.fabric.api.gamerule.v1.GameRuleFactory;
import net.fabricmc.fabric.api.gamerule.v1.GameRuleRegistry;
import net.minecraft.world.GameRules;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Raiosmon_Core implements ModInitializer {
	public static final String MOD_ID = "raiosmon_core";

	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    public static GameRules.Key<GameRules.BooleanRule> CAN_MOB_EXPLOSIONS_BREAK_BLOCKS;
	@Override
	public void onInitialize() {
		LOGGER.info("RaiosMon starting!");
        CAN_MOB_EXPLOSIONS_BREAK_BLOCKS = GameRuleRegistry.register(
                "canMobExplosionsBreakBlocks", GameRules.Category.MOBS, GameRuleFactory.createBooleanRule(true)
        );
	}
}