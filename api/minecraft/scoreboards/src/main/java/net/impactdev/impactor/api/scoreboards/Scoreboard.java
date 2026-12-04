package net.impactdev.impactor.api.scoreboards;

import net.impactdev.impactor.api.scoreboards.objectives.Objective;

/**
 *
 * @since 5.0.0
 */
public interface Scoreboard {

    /**
     * The {@link Objective} acts as both the identifier and title of a scoreboard. Objectives can declare
     * global rules for the scoreboard, which act as defaults should individual lines not have their
     * own rules.
     *
     * @return The objective associated with this scoreboard
     * @since 5.0.0
     */
    Objective objective();



}
