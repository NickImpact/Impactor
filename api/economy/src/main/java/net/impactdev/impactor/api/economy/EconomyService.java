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

package net.impactdev.impactor.api.economy;

import net.impactdev.impactor.api.core.Service;
import net.impactdev.impactor.api.economy.accounts.AccountManager;
import net.impactdev.impactor.api.economy.currency.CurrencyManager;
import net.impactdev.impactor.impl.economy.EconomyModule;
import net.kyori.adventure.key.Key;

/**
 * Represents the service responsible for processing monetary transactions across multiple types of currencies.
 *
 * @since 5.0.0
 */
public interface EconomyService extends Service {

    static EconomyService service() {
        return EconomyModule.service();
    }

    /**
     * Specifies the identifier bound to a given economy service implementation. This should be unique
     * to best identify your service from possible others.
     *
     * @return The identifier of the service
     * @since 6.0.0
     */
    Key identifier();

    /**
     * Acts as the general currency provider for the EconomyService. By nature, a currency
     * provider may support any number of currencies, ideally with at least one.
     *
     * <p>How currencies are registered is completely up to the implementation
     *
     * @return The provider for all registered currencies
     * @since 5.0.0
     */
    CurrencyManager currencies();

    /**
     * Provides a manager responsible for processing accounts on the service. This acts as the forefront
     * to account access to perform any actions against a target. How implementations provide and update
     * accounts is entirely up to the implementation.
     *
     * @return A global account manager
     * @since 6.0.0
     */
    AccountManager accounts();

}
