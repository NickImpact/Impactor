package net.impactdev.impactor.api.scoreboards.scores.formatters;

import net.impactdev.impactor.api.scoreboards.scores.ScoreFormatter;
import net.kyori.adventure.text.Component;

/**
 * Renders nothing versus the score itself. Use this if you wish for scores to be entirely hidden.
 *
 * @since 5.0.0
 */
public final class BlankFormatter implements ScoreFormatter {
    @Override
    public Component format(int score) {
        return Component.empty();
    }
}
