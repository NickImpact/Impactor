/*
 * This file is part of Impactor, licensed under the MIT License (MIT).
 *
 * Copyright (c) 2018-2025 NickImpact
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

package net.impactdev.impactor.api.economy.currency;

import net.impactdev.impactor.api.economy.events.EconomyEvents;
import net.kyori.adventure.key.Key;
import org.jetbrains.annotations.NotNull;

import java.util.Optional;
import java.util.Set;

/**
 * Maintains a record of all known currencies
 *
 * @since 5.0.0
 */
public interface CurrencyManager extends Iterable<Currency> {

    /**
     * Specifies the primary (or default) currency represented by the economy service.
     * This should always be present, and if not, indicates a problem with the implementation.
     *
     * <p>The primary currency will be used for commands by default without requiring a currency
     * to be specified.</p>
     *
     * @return The primary currency supported by the economy service
     * @throws IllegalStateException If no currency is capable of being accessed
     * @since 5.0.0
     */
    Currency primary();

    /**
     * Attempts to find a currency registered with the given identifier. If none can be
     * identified, this will return an empty optional.
     *
     * @param key The key for the currency
     * @return An optionally populated currency, if it exists
     * @since 5.0.0
     */
    Optional<Currency> currency(Key key);

    /**
     * Provides a set of currencies registered to the manager. Any currency within this list is active
     * for the runtime environment and permits transactions against it.
     *
     * @return
     * @since 6.0.0
     */
    Set<Currency> registered();

    /**
     * A mutable version of the currency registry, available for allowing dynamic registration of currencies
     * at runtime.
     *
     * @since 6.0.0
     */
    interface Mutable extends CurrencyManager {
        /**
         * Registers a currency with the registry. This should be locked to only be allowed during the
         * initial load of the selected economy service. Further attempts should be rejected.
         *
         * <p>To safely register currencies, subscribe to {@link EconomyEvents#REGISTER_CURRENCY}</p>
         *
         * @param currency The currency to register
         * @return Whether the currency was successfully registered
         * @since 6.0.0
         */
        boolean register(Currency currency);
    }




}
