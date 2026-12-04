package net.impactdev.impactor.api.scoreboards.objectives;

import net.impactdev.impactor.api.scoreboards.display.ScoreboardDisplayable;
import net.impactdev.impactor.api.scoreboards.scores.ScoreFormatter;

import java.util.Optional;

/**
 *
 * @since 5.0.0
 */
public interface Objective extends ScoreboardDisplayable {

    /**
     * Acts as the global rule for scores displayed on the scoreboard, if set. When set, any line which doesn't
     * specify its own rule will accept the objective's instead.
     *
     * @return
     * @since 6.0.0
     */
    Optional<ScoreFormatter> formatter();

    /**
     *
     *
     * @since 6.0.0
     */
    interface Builder {

        /**
         *
         *
         * @param formatter
         * @return
         * @since 5.0.0
         */
        Builder formatter(ScoreFormatter formatter);

        /**
         *
         * @return
         * @since 6.0.0
         */
        Objective build();
    }

}
