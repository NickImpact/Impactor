package net.impactdev.impactor.api.scoreboards.scores.formatters;

import net.impactdev.impactor.api.scoreboards.scores.ScoreFormatter;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.text.format.Style;

/**
 * Renders the value of a score using the given style.
 *
 * @param style The style used to format the score
 * @since 5.0.0
 */
public record StyleFormatter(Style style) implements ScoreFormatter {

    public static final StyleFormatter NO_STYLE = new StyleFormatter(Style.empty());
    public static final StyleFormatter SIDEBAR_DEFAULT = new StyleFormatter(Style.style(NamedTextColor.RED));
    public static final StyleFormatter PLAYER_LIST_DEFAULT = new StyleFormatter(Style.style(NamedTextColor.YELLOW));

    @Override
    public Component format(int score) {
        return Component.text(score).style(style);
    }
}
