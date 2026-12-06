package com.github.weepingmc.packet;

import com.github.weepingmc.packet.options.EntityMetaBuilder;
import org.bukkit.scoreboard.Team;
import org.jspecify.annotations.NullMarked;

/**
 * Some api handling packets.
 */
@NullMarked
public interface PacketPipeline {

    /**
     * Creates a new packet step builder.
     *
     * @return a new instance
     */
    PacketStepBuilder create();

    /**
     * Creates a entity metadata builder.
     *
     * @return a new instance
     */
    EntityMetaBuilder createEntityMetaBuilder();

    /**
     * Creates a team.
     *
     * @param name the team name
     * @return the created team
     */
    Team createTeam(String name);

    /**
     * Generates a random string.
     *
     * @param count   the number of characters
     * @param letters whether to include letters
     * @param numbers whether to include numbers
     * @return the random string
     */
    String generateRandomString(int count, boolean letters, boolean numbers);
}
