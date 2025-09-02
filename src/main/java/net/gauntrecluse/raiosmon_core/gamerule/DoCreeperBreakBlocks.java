package net.gauntrecluse.raiosmon_core.gamerule;

import net.fabricmc.fabric.api.gamerule.v1.GameRuleFactory;
import net.fabricmc.fabric.api.gamerule.v1.GameRuleRegistry;
import net.minecraft.world.GameRules;

public class DoCreeperBreakBlocks {
    public static final GameRules.Key<GameRules.BooleanRule> SHOULD_CREEPER_BREAK_BLOCKS = GameRuleRegistry.register(
            "doCreeperBreakBlocks", GameRules.Category.MOBS, GameRuleFactory.createBooleanRule(true)
    );
}
