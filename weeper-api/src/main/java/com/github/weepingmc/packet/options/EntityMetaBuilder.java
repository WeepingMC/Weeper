package com.github.weepingmc.packet.options;

import com.destroystokyo.paper.SkinParts;
import java.util.Set;
import net.kyori.adventure.text.Component;
import org.jspecify.annotations.NullMarked;

/**
 * Builder for entity metadata.
 */
@NullMarked
public interface EntityMetaBuilder {
    /**
     * Sets the entity status.
     *
     * @param entityStatus the entity status set
     * @return this builder
     */
    EntityMetaBuilder withEntityStatus(Set<EntityStatus> entityStatus);

    /**
     * Sets the custom name.
     *
     * @param component the custom name component
     * @return this builder
     */
    EntityMetaBuilder withCustomName(Component component);

    /**
     * Sets the skin parts.
     *
     * @param skinParts the skin parts
     * @return this builder
     */
    EntityMetaBuilder withSkinParts(SkinParts skinParts);
}
