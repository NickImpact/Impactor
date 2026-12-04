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

package net.impactdev.impactor.api.economy.transactions;

import net.impactdev.impactor.api.economy.accounts.Account;
import net.impactdev.impactor.api.economy.currency.Currency;
import org.jetbrains.annotations.NotNull;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

public interface EconomyTransaction {

    /**
     * Specifies the unique ID crafted for this particular transaction
     *
     * @return The unique ID of the transaction
     * @since 6.0.0
     */
    UUID uuid();

    /**
     * Specifies the currency used in the transaction.
     *
     * @return The currency used in the transaction
     * @since 6.0.0
     */
    Currency currency();

    /**
     * Specifies the account which requested the transaction.
     *
     * @return The account that started the transaction
     * @since 6.0.0
     */
    Optional<Account> source();

    /**
     * Specifies the account the transaction was applied to
     *
     * @return The account the transaction was applied to
     * @since 6.0.0
     */
    Account target();

    /**
     * Specifies the amount of money this transaction worked against. In the case of
     * a reset, this value should typically be equivalent to {@link BigDecimal#ZERO}.
     *
     * @return The amount of money processed by the transaction
     * @since 6.0.0
     */
    BigDecimal amount();

    /**
     * Specifies the type of operation this transaction represents
     *
     * @return The type of transaction
     * @since 6.0.0
     */
    TransactionType type();

    /**
     * Specifies the end result of this transaction. This should effectively detail
     * if the transaction was successful, or why it failed.
     *
     * @return The result of the transaction
     * @since 6.0.0
     */
    TransactionResult result();

    /**
     * Specifies the time a transaction occurred. This is primarily useful for logic
     * which may wish to keep track of transactions performed on an account.
     *
     * @return The instant this transaction occurred
     * @since 6.0.0
     */
    Instant timestamp();

    /**
     * Specifies if the result of this transaction was successful. Any other transaction
     * result will ensure this method returns false.
     *
     * @return <code>true</code> if successful, <code>false</code> otherwise
     * @since 6.0.0
     */
    default boolean successful() {
        return this.result() == TransactionResult.SUCCESS;
    }

    /**
     * Attempts to roll back this transaction to the moment before it occurred, assuming the transaction
     * was actually successful and processed.
     *
     * @return
     * @since 6.0.0
     */
    default CompletableFuture<EconomyTransaction> rollback() {
        if (this.successful()) {
            BigDecimal amount = this.amount();
            TransactionType type = switch(this.type()) {
                case WITHDRAW -> TransactionType.DEPOSIT;
                case DEPOSIT -> TransactionType.WITHDRAW;
                default -> this.type();
            };
        }

        return null;
    }
}
