package net.impactdev.impactor.bundled.economy.transactions;

import net.impactdev.impactor.api.economy.accounts.Account;
import net.impactdev.impactor.api.economy.currency.Currency;
import net.impactdev.impactor.api.economy.transactions.EconomyTransaction;
import net.impactdev.impactor.api.economy.transactions.TransactionType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.Arrays;
import java.util.Objects;
import java.util.concurrent.CompletableFuture;

/**
 * The request for a transaction before it is processed.
 *
 * @param currency
 * @param source
 * @param target
 * @param amount
 * @param type
 * @param timestamp
 * @since 6.0.0
 */
public record TransactionRequest(
        Currency currency,
        @Nullable Account source,
        Account target,
        BigDecimal amount,
        TransactionType type,
        Instant timestamp
) { }
