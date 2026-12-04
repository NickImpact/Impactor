package net.impactdev.impactor.api.scoreboards.scores;

import net.impactdev.impactor.api.scoreboards.objectives.Objective;
import net.minecraft.world.scores.Team;
import org.jetbrains.annotations.Nullable;

import java.util.Optional;

/**
 * Represents the integer value meant to represent the score of a {@link Team}. Scores control the order of
 * lines on a scoreboard, where higher values take precedence over lower values.
 * <p>Using formatters, we can optionally change the format of a score, rendering it as desired or not
 * at all. Scores can even be replaced with text components. While this text may be whatever we desire,
 * including integers, the internal score value is what will ultimately control the position of a line.</p>
 *
 * @since 5.0.0
 */
public interface Score {

    static Builder builder() {
        return Impactor.registry().require(Builder.class);
    }

    static Score of(int value, @Nullable ScoreFormatter formatter) {
        return builder().score(value).formatter(formatter).build();
    }

    /**
     * The internal score value. This value will control the line position on the scoreboard, with higher
     * values taking precedence over lower values.
     *
     * @return The represented score
     * @since 5.0.0
     */
    int value();

    /**
     * The formatter used to render the score. If null, the score will render using the {@link Objective objective's}
     * formatter if set, or simply default to displaying the integer value.
     *
     * @return The formatter used to render the score
     * @since 6.0.0
     */
    Optional<ScoreFormatter> formatter();

    /**
     * @since 5.0.0
     */
    interface Builder {

        /**
         *
         * @param score
         * @return
         * @since 5.0.0
         */
        Builder score(int score);

        /**
         *
         * @param formatter
         * @return
         * @since 5.0.0
         */
        Builder formatter(@Nullable ScoreFormatter formatter);

        /**
         *
         * @return
         * @since 6.0.0
         */
        Score build();

    }

}
