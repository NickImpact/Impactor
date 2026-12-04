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

package net.impactdev.impactor.api.economy.accounts;

import com.google.errorprone.annotations.CanIgnoreReturnValue;
import net.impactdev.impactor.api.economy.currency.Currency;
import net.impactdev.impactor.api.economy.transactions.EconomyTransaction;
import org.jetbrains.annotations.NotNull;

import java.math.BigDecimal;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * An account is a balance manager against a variable number of currencies representing a singular entity.
 *
 * @since 6.0.0
 */
public interface Account {

    /**
     * The owner of the account, which need not be a player. Each account is linked to a singular currency,
     * versus a set of currencies. This helps in two ways, direct data management and allowing data to not
     * have to be ignored in memory due to a currency definition disappearing.
     *
     * @return The UUID of the owner for this account
     * @since 6.0.0
     */
    UUID owner();

    /**
     * Represents the current balance of the account.
     *
     * @param currency The currency to check the balance of
     * @return The balance of the account
     * @since 6.0.0
     */
    BigDecimal balance(final @NotNull Currency currency);

    /**
     * Attempts to set the balance of this account to the given amount.
     *
     * @param currency The currency to set the balance of this account to
     * @param amount The amount of money to set the account to
     * @return A transaction built with details on the request
     * @since 6.0.0
     */
    @CanIgnoreReturnValue
    CompletableFuture<EconomyTransaction> set(final Currency currency, final BigDecimal amount);

    /**
     * Attempts to reset the balance of the account to the default balance set by the {@link Currency}.
     *
     * @param currency The currency to reset the balance of
     * @return A transaction built with details on the request
     * @since 6.0.0
     */
    @CanIgnoreReturnValue
    CompletableFuture<EconomyTransaction> reset(final Currency currency);

    /**
     * Attempts to deposit the given amount into the account.
     *
     * @param currency The currency to deposit the amount into
     * @param amount The amount of money to deposit
     * @return A transaction built with details on the request
     * @since 6.0.0
     */
    @CanIgnoreReturnValue
    CompletableFuture<EconomyTransaction> deposit(final Currency currency, final BigDecimal amount);

    /**
     * Attempts to withdraw the given amount from the account.
     *
     * @param currency The currency to withdraw the amount from
     * @param amount The amount to withdraw
     * @return A transaction built with details on the request
     * @since 6.0.0
     */
    @CanIgnoreReturnValue
    CompletableFuture<EconomyTransaction> withdraw(final Currency currency, final BigDecimal amount);

    /**
     * Attempts to transfer funds from the account to the target account.
     *
     * @param currency The currency to transfer the funds from
     * @param amount The amount to transfer from the account to the target
     * @param to     The Account receiving the funds
     * @return A transaction built with details on the request
     * @since 6.0.0
     */
    @CanIgnoreReturnValue
    CompletableFuture<EconomyTransaction> transfer(final Currency currency, final BigDecimal amount, final Account to);

    /**
     * Provides a set of recorded transactions known against this account. Every call that can affect
     * the balance of an account should be recorded, whether successful or not, to provide an audit
     * trail for necessary requests.
     *
     * @param limit The max number of transactions that can be returned by the query
     * @return A sorted set of transactions recorded against this account
     * @since 6.0.0
     */
    CompletableFuture<Set<EconomyTransaction>> transactions(int limit);

    /**
     * Provides a set of recorded transactions known against this account. Every call that can affect
     * the balance of an account should be recorded, whether successful or not, to provide an audit
     * trail for necessary requests.
     *
     * @param currency The currency to focus
     * @param limit The max number of transactions that can be returned by the query
     * @return A sorted set of transactions recorded against this account
     * @since 6.0.0
     */
    CompletableFuture<Set<EconomyTransaction>> transactions(Currency currency, int limit);
}
