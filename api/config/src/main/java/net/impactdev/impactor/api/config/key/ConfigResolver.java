package net.impactdev.impactor.api.config.key;

import net.impactdev.impactor.api.config.adapter.ConfigurationAdapter;

/**
 * Represents a function that resolves a value from a {@link ConfigurationAdapter}.
 *
 * @param <T> The type of value to resolve
 * @since 6.0.0
 */
@FunctionalInterface
public interface ConfigResolver<T> {

    /**
     * Resolves the value from the given adapter.
     *
     * @param adapter The adapter to resolve from
     * @return The resolved value
     * @since 6.0.0
     */
    T resolve(ConfigurationAdapter adapter);

}
