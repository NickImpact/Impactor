/*
 * This file is part of Impactor, licensed under the MIT License (MIT).
 *
 * Copyright (c) 2018-2022 NickImpact
 *
 * Permission is hereby granted, free of charge, to any person obtaining a copy
 * of this software and associated documentation files (the "Software"), to deal
 * in the Software without restriction, including without limitation the rights
 * to use, copy, modify, merge, publish, distribute, sublicense, and/or sell
 * copies of the Software, and to permit persons to whom the Software is
 * furnished to do so, subject to the following conditions:
 *
 * The above copyright notice and this permission notice shall be included in
 * all copies or substantial portions of the Software.
 *
 * THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR
 * IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY,
 * FITNESS FOR A PARTICULAR PURPOSE AND NONINFRINGEMENT. IN NO EVENT SHALL THE
 * AUTHORS OR COPYRIGHT HOLDERS BE LIABLE FOR ANY CLAIM, DAMAGES OR OTHER
 * LIABILITY, WHETHER IN AN ACTION OF CONTRACT, TORT OR OTHERWISE, ARISING FROM,
 * OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS IN
 * THE SOFTWARE.
 *
 */

package net.impactdev.impactor.api.config.key;

import com.google.common.collect.ImmutableMap;
import net.impactdev.impactor.api.config.adapter.ConfigurationAdapter;

import java.util.List;
import java.util.Map;
import java.util.function.Function;

/**
 * A factory interface meant for creating {@link ConfigKey ConfigKeys}. A set of helper functions exist
 * for creating common types of keys. For further key types, make use of the {@link #key(ConfigResolver)} method
 * to generate custom key loaders.
 *
 * @param <T> The value type of the key
 * @since 6.0.0
 */
@FunctionalInterface
public interface ConfigKeyFactory<T> {

    ConfigKeyFactory<Boolean> BOOLEAN = ConfigurationAdapter::getBoolean;
    ConfigKeyFactory<String> STRING = ConfigurationAdapter::getString;
    ConfigKeyFactory<Integer> INTEGER = ConfigurationAdapter::getInteger;
    ConfigKeyFactory<Long> LONG = ConfigurationAdapter::getLong;
    ConfigKeyFactory<Double> DOUBLE = ConfigurationAdapter::getDouble;
    ConfigKeyFactory<Float> FLOAT = ConfigurationAdapter::getFloat;
    ConfigKeyFactory<List<String>> STRING_LIST = ConfigurationAdapter::getStringList;
    ConfigKeyFactory<Map<String, String>> STRING_MAP = (config, path, def) -> ImmutableMap.copyOf(config.getStringMap(path, ImmutableMap.of()));

    /**
     * Creates a new {@link ConfigKey} using the given {@link Function}.
     *
     * @param resolver The function to use to extract the value from the config
     * @return A new {@link ConfigKey}
     * @param <T> The value type of the key
     * @since 6.0.0
     */
    static <T> ConfigKey<T> key(ConfigResolver<T> resolver) {
        return new ConfigKeyImpl<>(resolver);
    }

    /**
     * A wrapper function for a {@link ConfigKey}, marking it as incapable of being reloaded
     * during the runtime process.
     *
     * @param key The key to mark as not reloadable
     * @return The updated key
     * @param <T> The value type of the key
     * @since 6.0.0
     */
    static <T> ConfigKey<T> notReloadable(ConfigKey<T> key) {
        ((ConfigKey.Mutable) key).setReloadable(false);
        return key;
    }

    /**
     * Creates a new boolean-based {@link ConfigKey} using the given path and default value.
     *
     * @param path The path to the value in the config
     * @param def The default value to use if the value is not present
     * @return A new boolean-based {@link ConfigKey}
     * @since 6.0.0
     */
    static ConfigKey<Boolean> booleanKey(String path, boolean def) {
        return key(new BuiltinResolver<>(BOOLEAN, path, def));
    }

    /**
     * Creates a new string-based {@link ConfigKey} using the given path and default value.
     *
     * @param path The path to the value in the config
     * @param def The default value to use if the value is not present
     * @return A new string-based {@link ConfigKey}
     * @since 6.0.0
     */
    static ConfigKey<String> stringKey(String path, String def) {
        return key(new BuiltinResolver<>(STRING, path, def));
    }

    /**
     * Creates a new integer-based {@link ConfigKey} using the given path and default value.
     *
     * @param path The path to the value in the config
     * @param def The default value to use if the value is not present
     * @return A new integer-based {@link ConfigKey}
     * @since 6.0.0
     */
    static ConfigKey<Integer> intKey(String path, int def) {
        return key(new BuiltinResolver<>(INTEGER, path, def));
    }

    /**
     * Creates a new long-based {@link ConfigKey} using the given path and default value.
     *
     * @param path The path to the value in the config
     * @param def The default value to use if the value is not present
     * @return A new long-based {@link ConfigKey}
     * @since 6.0.0
     */
    static ConfigKey<Long> longKey(String path, long def) {
        return key(new BuiltinResolver<>(LONG, path, def));
    }

    /**
     * Creates a new double-based {@link ConfigKey} using the given path and default value.
     *
     * @param path The path to the value in the config
     * @param def The default value to use if the value is not present
     * @return A new double-based {@link ConfigKey}
     * @since 6.0.0
     */
    static ConfigKey<Double> doubleKey(String path, double def) {
        return key(new BuiltinResolver<>(DOUBLE, path, def));
    }

    /**
     * Creates a new float-based {@link ConfigKey} using the given path and default value.
     *
     * @param path The path to the value in the config
     * @param def The default value to use if the value is not present
     * @return A new float-based {@link ConfigKey}
     * @since 6.0.0
     */
    static ConfigKey<Float> floatKey(String path, float def) {
        return key(new BuiltinResolver<>(FLOAT, path, def));
    }

    /**
     * Creates a new {@link ConfigKey} for a list of strings.
     *
     * @param path The path to the value in the config
     * @param def The default value to use if the value is not present
     * @return A new {@link ConfigKey}
     * @since 6.0.0
     */
    static ConfigKey<List<String>> stringListKey(String path, List<String> def) {
        return key(new BuiltinResolver<>(STRING_LIST, path, def));
    }

    /**
     * Creates a new {@link ConfigKey} for a map of strings to strings.
     *
     * @param path The path to the value in the config
     * @return A new {@link ConfigKey}
     * @since 6.0.0
     */
    static ConfigKey<Map<String, String>> mapKey(String path) {
        return key(new BuiltinResolver<>(STRING_MAP, path, null));
    }

    /**
     * Extracts the value from the config.
     *
     * @param adapter the configuration adapter
     * @param path the path where the value is
     * @param def the default value
     * @return the value
     * @since 6.0.0
     */
    T get(ConfigurationAdapter adapter, String path, T def);

    /**
     * A {@link ConfigKeyFactory} bound to a given {@code path}.
     *
     * @param <T> the value type
     * @since 6.0.0
     */
    class BuiltinResolver<T> implements ConfigResolver<T> {
        private final ConfigKeyFactory<T> factory;
        private final String path;
        private final T def;

        BuiltinResolver(ConfigKeyFactory<T> factory, String path, T def) {
            this.factory = factory;
            this.path = path;
            this.def = def;
        }

        @Override
        public T resolve(ConfigurationAdapter adapter) {
            return this.factory.get(adapter, this.path, this.def);
        }
    }

}
