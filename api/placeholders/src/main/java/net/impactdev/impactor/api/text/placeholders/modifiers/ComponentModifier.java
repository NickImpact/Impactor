package net.impactdev.impactor.api.text.placeholders.modifiers;

import net.kyori.adventure.text.Component;
import org.jetbrains.annotations.NotNull;

/**
 * Represents a modifier capable of applying edits as applicable to an incoming placeholder.
 *
 * @since 6.0.0
 */
@FunctionalInterface
public interface ComponentModifier {

    /**
     * Modifies the given component as applicable to the placeholder.
     *
     * @param component The component to modify
     * @return The modified component
     * @since 6.0.0
     */
    @NotNull
    Component modify(final @NotNull Component component);

}
