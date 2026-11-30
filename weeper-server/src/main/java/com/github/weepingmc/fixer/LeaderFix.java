package com.github.weepingmc.fixer;

import com.mojang.datafixers.DSL;
import com.mojang.datafixers.DataFix;
import com.mojang.datafixers.TypeRewriteRule;
import com.mojang.datafixers.schemas.Schema;
import net.minecraft.util.datafix.fixes.References;

public class LeaderFix extends DataFix {
    public LeaderFix(Schema outputSchema) {
        super(outputSchema, false);
    }

    @Override
    protected TypeRewriteRule makeRule() {
        return this.fixTypeEverywhereTyped(
                "RemoveLeaderGameRule",
                this.getInputSchema().getType(References.LEVEL),
                input -> input.update(
                        DSL.remainderFinder(),
                        tag -> tag.update("game_rules",
                                dynamic -> dynamic.remove("minecraft:leader_zombie_bonus")
                        )
                )
        );
    }
}
