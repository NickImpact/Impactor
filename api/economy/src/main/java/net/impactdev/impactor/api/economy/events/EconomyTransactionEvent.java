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

package net.impactdev.impactor.api.economy.events;

import net.impactdev.impactor.api.economy.accounts.Account;
import net.impactdev.impactor.api.economy.currency.Currency;
import net.impactdev.impactor.api.economy.transactions.EconomyTransaction;
import net.impactdev.impactor.api.economy.transactions.TransactionType;
import net.impactdev.impactor.api.core.events.Cancellable;
import org.jetbrains.annotations.NotNull;
import org.spongepowered.eventgen.annotations.GenerateFactoryMethod;
import org.spongepowered.eventgen.annotations.NoFactoryMethod;

import java.math.BigDecimal;
import java.util.Optional;

/**
 * Details the event of a transaction occurring on the economy service.
 *
 * @since 6.0.0
 */
@NoFactoryMethod
public interface EconomyTransactionEvent {

    /**
     * Details the transaction details just before a transaction is queued. By nature, this event can be canceled
     * to stop the transaction from occurring at all.
     *
     * @since 6.0.0
     */
    @GenerateFactoryMethod
    interface Pre extends EconomyTransactionEvent, Cancellable {

        /**
         * The currency to be used during the transaction.
         *
         * @return The transaction's currency
         * @since 6.0.0
         */
        Currency currency();

        /**
         * The account responsible for queueing the transaction.
         *
         * @return The source account
         * @since 6.0.0
         */
        Account source();

        /**
         * An optionally populated account when the transaction represents a transfer.
         *
         * @return A target account, if necessary
         * @since 6.0.0
         */
        Optional<Account> recipient();

        /**
         * Specifies the amount that'll be transacted during this transaction
         *
         * @return The value of currency
         * @since 6.0.0
         */
        BigDecimal amount();

        /**
         * Specifies the transaction type of the transaction
         *
         * @return The transaction type
         * @since 6.0.0
         */
        TransactionType type();

    }

    /**
     * Details the results of a transaction after it has been issued.
     *
     * @since 6.0.0
     */
    @GenerateFactoryMethod
    interface Post extends EconomyTransactionEvent {

        /**
         * Represents the transaction that has now taken place. At this point, the transaction cannot be canceled
         * but can be rolled back.
         *
         * @return The transaction
         * @since 6.0.0
         */
        EconomyTransaction transaction();

    }

    /**
     * Specifies details of a transaction when it is being rolled back
     *
     * @since 6.0.0
     */
    @GenerateFactoryMethod
    interface Rollback extends EconomyTransactionEvent {

        /**
         * The transaction being rolled back
         *
         * @return The target transaction
         * @since 6.0.0
         */
        EconomyTransaction transaction();

    }

}
