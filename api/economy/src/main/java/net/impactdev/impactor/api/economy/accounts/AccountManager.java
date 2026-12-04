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

import net.impactdev.impactor.api.economy.currency.Currency;
import net.impactdev.impactor.bundled.economy.accounts.AccountSnapshot;

import java.util.Optional;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * Represents the method for serving {@link Account accounts} to requesting services. The idea behind
 * the manager is that it can provide this data in a way that not only served from a data store, but
 * with a maintained cache capable of being updated on a transaction, no matter the source.
 *
 * @since 6.0.0
 */
public interface AccountManager {

    /**
     * Attempts to retrieve an account associated with the given {@link UUID} from
     * the manager cache synchronously, if it is loaded and available. This method
     * cannot be expected to always return a result but is available for operations
     * that must try to avoid I/O interactions.
     *
     * @param uuid The UUID of the account
     * @return An account if one is loaded, otherwise an empty optional
     * @since 6.0.0
     */
    Optional<Account> tryGetNow(UUID uuid);

    /**
     * Gets or creates an account for the given {@link UUID} and {@link Currency}.
     * Due to the nature of account fetching, this operation is expected to carry
     * some element of asynchronous loading on the first request for an account. How
     * implementations handle accounts post-first-load request is up to them.
     *
     * <p>If account creation is necessary, due to no account existing for the
     * target UUID, a lookup will be attempted to find a valid Minecraft
     * user. If none exists, the account will be considered virtual.</p>
     *
     * @param uuid The UUID of the account holder
     * @return A future wrapping the request for the target account
     * @since 6.0.0
     */
    CompletableFuture<Account> getOrCreate(UUID uuid);

    /**
     * Marks the account matching the criteria given as deleted. Implementations
     * can choose how this functionality works. For instance, this could act as
     * an outright deletion, completely getting rid of the account. Or in another
     * case, the account could simply be marked as deleted but not removed from storage,
     * should the need arise to restore said account.
     *
     * @param uuid The UUID of the account holder
     * @return A future indicating the status of the deletion
     * @since 6.0.0
     */
    CompletableFuture<Void> delete(UUID uuid);

    /**
     * Provides a set of accounts that are performing the best for a particular currency, sorted
     * by value in descending order. This method defaults to only allowing the 10 best accounts
     * to be selected for this request.
     *
     * @param currency The target currency for the lookup
     * @return The 10 best performing accounts for a currency
     * @since 6.0.0
     */
    default CompletableFuture<Set<AccountSnapshot>> best(Currency currency) {
        return this.best(currency, 10);
    }

    /**
     * Provides a set of accounts that are performing the best for a particular currency, sorted
     * by value in descending order.
     *
     * @param currency The target currency for the lookup
     * @param limit The amount to actually show for the lookup
     * @return The best performing accounts for a currency
     * @since 6.0.0
     */
    CompletableFuture<Set<AccountSnapshot>> best(Currency currency, int limit);

}
