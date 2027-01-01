package com.github.weepingmc.fixer;

import ca.spottedleaf.converter.DataConverter;
import ca.spottedleaf.converter.types.MapType;
import ca.spottedleaf.dataconverter.minecraft.datatypes.MCTypeRegistry;

public final class VanillaLeaderFix {
    private VanillaLeaderFix() {
    }

    public static void register(int version) {
        MCTypeRegistry.LEVEL.addStructureConverter(new DataConverter<>(version) {
            @Override
            public MapType convert(final MapType data, final long sourceVersion, final long toVersion) {
                final MapType gameRules = data.getMap("game_rules");
                if (gameRules == null) {
                    return null;
                }
                gameRules.remove("minecraft:leader_zombie_bonus"); // Weeper - delete leader zombie bonus
                return null;
            }
        });
    }

}
