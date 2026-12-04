package net.impactdev.impactor.api.scoreboards.display;

import net.impactdev.impactor.api.scoreboards.text.ScoreboardComponent;

import java.util.Optional;

/**
 * Represents an element of a scoreboard.
 *
 * @since 6.0.0
 */
public interface ScoreboardDisplayable {

    /**
     *
     *
     * @return
     * @since 6.0.0
     */
    ScoreboardComponent component();

    /**
     *
     * @return
     * @since 6.0.0
     */
    Optional<UpdatePolicy> updater();

}
