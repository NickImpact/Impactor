package net.impactdev.impactor.api.scoreboards.content;

import net.impactdev.impactor.api.scoreboards.display.ScoreboardDisplayable;
import net.impactdev.impactor.api.scoreboards.scores.Score;
import net.impactdev.impactor.api.scoreboards.scores.ScoreFormatter;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/**
 *
 *
 * @since 5.0.0
 */
public interface ScoreboardLine extends ScoreboardDisplayable {

    /**
     * Creates a new empty scoreboard line. Lines in this nature have no updater and render no content. The score
     * will be displayed according to the objective's default formatter.
     *
     * @param score
     * @return A new empty scoreboard line.
     * @since 6.0.0
     */
    static ScoreboardLine empty(int score) {
        return Impactor.registry().require(Factory.class).empty(Score.of(score, null));
    }

    /**
     * Creates a new empty scoreboard line. Lines in this nature have no updater and render no content. The score
     * is capable of being displayed according to the given formatter or using the objective's default formatter.
     *
     * @return A new empty scoreboard line.
     * @since 6.0.0
     */
    static ScoreboardLine empty(int score, @Nullable ScoreFormatter formatter) {
        return Impactor.registry().require(Factory.class).empty(Score.of(score, formatter));
    }

    /**
     *
     *
     * @return
     * @since 5.0.0
     */
    @NotNull
    Score score();

    /**
     * @since 5.0.0
     */
    interface Factory {

        /**
         *
         *
         * @param score
         * @return
         * @since 6.0.0
         */
        ScoreboardLine empty(final @NotNull Score score);

    }

}
