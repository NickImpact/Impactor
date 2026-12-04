package net.impactdev.impactor.api.scoreboards.scores;

import net.impactdev.impactor.api.scoreboards.content.ScoreboardLine;
import net.kyori.adventure.text.Component;

/**
 * Responsible for formatting the score on a {@link ScoreboardLine}.
 *
 * @since 5.0.0
 */
@FunctionalInterface
public interface ScoreFormatter {

    /**
     * Formats the score of a particular line into a renderable {@link Component}.
     *
     * @param score The score to format
     * @return The formatted score
     */
    Component format(int score);

}
