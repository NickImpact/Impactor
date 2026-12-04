package net.impactdev.impactor.api.config;

import net.impactdev.impactor.api.config.adapter.ConfigurationAdapter;
import net.impactdev.impactor.api.config.key.ConfigKey;
import net.impactdev.impactor.api.config.key.ConfigKeyFactory;

public interface KeyedConfiguration {

    /**
     * Fetches a value from the configuration using the key as its focus point.
     *
     * @param key The key denoting the configuration content path
     * @return The value at the given path, or the key's default value
     * @param <T> The type of value represented by the key
     * @since 6.0.0
     */
    <T> T get(ConfigKey<T> key);

    /**
     * Reloads the configuration, adopting new values from the config into memory.
     * This will only apply to keys not extended by {@link ConfigKeyFactory#notReloadable(ConfigKey)}
     *
     * @since 6.0.0
     */
    void reload();

    /**
     * Creates a new configuration builder.
     *
     * @return A new configuration builder
     * @since 6.0.0
     */
    static KeyedConfiguration.Builder builder() {
        return new KeyedConfigurationImpl.KeyedConfigurationBuilder();
    }

    /**
     * @since 6.0.0
     */
    interface Builder {

        /**
         * Sets the adapter to use for loading and saving the configuration.
         *
         * @param adapter The adapter to use for loading and saving the configuration
         * @return This builder
         * @since 6.0.0
         */
        Builder adapter(ConfigurationAdapter adapter);

        /**
         * Registers a class containing {@link ConfigKey}s to this configuration.
         * The class will be scanned for static fields of the {@link ConfigKey} type.
         *
         * @param provider The class containing keys to register
         * @return This builder
         * @since 6.0.0
         */
        Builder keys(Class<?> provider);

        /**
         * Builds the configuration.
         *
         * @return The built configuration
         * @since 6.0.0
         */
        KeyedConfiguration build();
    }

}
