package net.impactdev.impactor.api.text;

import net.kyori.adventure.pointer.Pointered;
import net.kyori.adventure.pointer.Pointers;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.minimessage.MiniMessage;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/**
 * A text processor built on a {@link MiniMessage}-backing,
 *
 * @since 6.0.0
 */
public interface ComponentProcessor {

    /**
     * Returns a component processor using the default MiniMessage implementation.
     *
     * @return A component processor using {@link net.kyori.adventure.text.minimessage.MiniMessage}
     * as its backing implementation
     * @since 6.0.0
     */
    @NotNull
    static ComponentProcessor mini() {
        return Impactor.registry().require(Factory.class).mini();
    }

    /**
     * Returns a component processor built to use the provided MiniMessage implementation.
     *
     * @param delegate The delegate MiniMessage implementation to use
     * @return A component processor using the provided delegate MiniMessage implementation
     * @since 6.0.0
     */
    static ComponentProcessor mini(@NotNull MiniMessage delegate) {
        return Impactor.registry().require(Factory.class).mini(delegate);
    }

    /**
     * Resolves a component using the input string. This will parse the result without
     * relativity or argument context.
     *
     * @param input The input text to parse
     * @return The resulting component
     * @since 6.0.0
     */
    default Component parse(@NotNull String input) {
        return this.parse(input, null, Pointers.empty());
    }

    /**
     * Resolves a component relative to the given audience, using the input string
     * and the provided context as necessary to build out the resulting component.
     *
     * @param input The input text to parse
     * @param relative The relative target for resolution
     * @param context Contextual arguments necessary for parsing the input text
     * @return The resulting component
     * @since 6.0.0
     */
    Component parse(@NotNull String input, @Nullable Pointered relative, @NotNull Pointers context);

    /**
     * @since 6.0.0
     */
    interface Factory {

        /**
         *
         *
         * @return A component processor using {@link net.kyori.adventure.text.minimessage.MiniMessage}
         * as its backing implementation
         * @since 6.0.0
         */
        ComponentProcessor mini();

        /**
         *
         *
         * @param delegate The delegate MiniMessage implementation to use
         * @return A component processor using the provided delegate MiniMessage implementation
         * @since 6.0.0
         */
        ComponentProcessor mini(MiniMessage delegate);
    }

}
