package net.impactdev.impactor.api.scoreboards.scores.formatters;

import net.impactdev.impactor.api.scoreboards.scores.ScoreFormatter;
import net.kyori.adventure.text.Component;

/**
 * Renders a text component instead of the integer based score
 *
 * @param component The component to display versus the score
 * @since 5.0.0
 */
public record FixedFormatter(Component component) implements ScoreFormatter {
    @Override
    public Component format(int score) {
        return this.component;
    }
}
