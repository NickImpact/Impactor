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

import net.impactdev.impactor.api.config.adapter.ConfigurationAdapter;

/**
 * Represents a key in the configuration.
 *
 * @param <T> the value type
 * @since 5.0.0
 */
public sealed interface ConfigKey<T> permits ConfigKeyImpl {

    /**
     * Resolves and returns the value mapped to this key using the given config instance.
     *
     * @param adapter the config adapter instance
     * @return the value mapped to this key
     * @since 5.0.0
     */
    T get(ConfigurationAdapter adapter);

    /**
     * Resolves the mapped ordinal index of this key. This is assigned when keys are mapped
     * to a host {@link net.impactdev.impactor.api.config.KeyedConfiguration}, and is used
     * to resolve values in an O(1) manner.
     *
     * @return The ordinal index of this key
     * @since 5.0.0
     */
    int ordinal();

    /**
     * Specifies whether the value of this key can be reloaded from the configuration during the
     * runtime environment.
     *
     * @return <code>true</code> if the value can be reloaded, <code>false</code> otherwise.
     * @since 5.0.0
     */
    boolean reloadable();

    interface Mutable {

        /**
         *
         *
         * @param reloadable The reloadable state to set for this key
         * @since 6.0.0
         */
        void setReloadable(boolean reloadable);

        /**
         *
         * @param ordinal The ordinal index to assign to this key
         * @since 6.0.0
         */
        void setOrdinal(int ordinal);

    }

}
