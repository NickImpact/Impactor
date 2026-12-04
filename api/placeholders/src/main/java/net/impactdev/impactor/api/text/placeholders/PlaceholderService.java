package net.impactdev.impactor.api.text.placeholders;

import net.impactdev.impactor.api.core.Service;
import net.impactdev.impactor.api.text.placeholders.modifiers.ComponentModifier;
import net.kyori.adventure.key.Key;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.NotNull;

import java.util.Map;
import java.util.Optional;

/**
 * @since 6.0.0
 */
public interface PlaceholderService extends Service {

    /**
     * Attempts to locate a parser registered under the given key.
     *
     * @param key The key the parser is registered under
     * @return A parser if one is found, otherwise an empty optional
     * @since 6.0.0
     */
    Optional<PlaceholderParser> parser(final @NotNull Key key);

    /**
     * Retrieves the registered mapping of placeholder parsers.
     *
     * @return The registered mapping of placeholder parsers
     * @since 6.0.0
     */
    Map<Key, PlaceholderParser> parsers();

    /**
     * Attempts to locate a modifier registered under the given identifier.
     *
     * @param identifier The identifier the modifier is registered under
     * @return A modifier if one is found, otherwise an empty optional
     * @since 6.0.0
     */
    Optional<ComponentModifier> modifier(final char identifier);

    /**
     * Retrieves the mapping of registered component modifiers.
     *
     * @return The mapping of registered component modifiers
     * @since 6.0.0
     */
    Map<Character, ComponentModifier> modifiers();

    /**
     * @since 6.0.0
     */
    @ApiStatus.Internal
    interface Mutable extends PlaceholderService {

        /**
         * Registers a placeholder parser under the given key.
         *
         * @param key The key to register the parser under
         * @param parser The parser to register
         * @since 6.0.0
         */
        void registerParser(final @NotNull Key key, final @NotNull PlaceholderParser parser);

        /**
         * Registers a component modifier.
         *
         * @param identifier The identifier to register the modifier under
         * @param modifier The modifier to register
         * @since 6.0.0
         */
        void registerModifier(final char identifier, final @NotNull ComponentModifier modifier);

    }

}
