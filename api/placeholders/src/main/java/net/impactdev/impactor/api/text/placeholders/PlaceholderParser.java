package net.impactdev.impactor.api.text.placeholders;

import net.kyori.adventure.pointer.Pointered;
import net.kyori.adventure.pointer.Pointers;
import net.kyori.adventure.text.Component;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public interface PlaceholderParser {

    /**
     * Parses a placeholder given a target audience and, where necessary, additional context. Both elements
     * could be empty and even ignored, but are supplied purely to allow certain elements to parse data
     * in a streamlined fashion.
     *
     * @param relative The identifiable target this placeholder is parsing relative to
     * @param context Additional sets of context which might be useful for helping parse a particular placeholder
     * @return A result indicating the processing of this particular placeholder
     * @since 6.0.0
     */
    @NotNull
    Component parse(final @Nullable Pointered relative, final @NotNull PlaceholderArguments arguments, final @NotNull Pointers context);

}
