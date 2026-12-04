package net.impactdev.impactor.bundled.economy.accounts;

import net.impactdev.impactor.api.economy.EconomyService;
import net.impactdev.impactor.api.economy.accounts.Account;
import net.impactdev.impactor.api.economy.currency.Currency;
import net.impactdev.impactor.api.economy.transactions.EconomyTransaction;
import net.impactdev.impactor.api.economy.transactions.TransactionResult;
import net.impactdev.impactor.api.economy.transactions.TransactionType;
import net.impactdev.impactor.api.schedulers.utility.Futures;
import net.impactdev.impactor.bundled.economy.exceptions.UnknownCurrencyException;
import net.impactdev.impactor.bundled.economy.storage.EconomyStorageImplementation;
import net.impactdev.impactor.bundled.economy.transactions.TransactionBuilder;
import net.impactdev.impactor.bundled.economy.transactions.TransactionRequest;
import org.jetbrains.annotations.NotNull;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

public final class ImpactorAccount implements Account {

    private final EconomyStorageImplementation storage;

    private final UUID owner;
    private final Map<Currency, BigDecimal> balances;

    private ImpactorAccount(final EconomyStorageImplementation storage, final UUID owner, final Map<Currency, BigDecimal> balances) {
        this.storage = storage;
        this.owner = owner;
        this.balances = balances;
    }

    public static Account create(final EconomyStorageImplementation storage, final UUID owner, final Map<Currency, BigDecimal> balances) {
        var service = EconomyService.service();
        Map<Currency, BigDecimal> initial = new HashMap<>(balances);

        for (Currency currency : service.currencies()) {
            initial.putIfAbsent(currency, currency.properties().starting());
        }

        return new ImpactorAccount(storage, owner, initial);
    }

    @Override
    public @NotNull UUID owner() {
        return this.owner;
    }

    @Override
    public @NotNull BigDecimal balance(@NotNull Currency currency) {
        if (!this.balances.containsKey(currency)) {
            throw new UnknownCurrencyException(currency);
        }

        return this.balances.get(currency);
    }

    @Override
    public @NotNull CompletableFuture<EconomyTransaction> set(@NotNull Currency currency, @NotNull BigDecimal amount) {
        return Futures.execute(() -> {
            TransactionResult result = TransactionResult.SUCCESS;
            if (amount.compareTo(currency.properties().minimum()) < 0) {
                result = TransactionResult.INVALID;
            } else if (amount.compareTo(currency.properties().maximum()) > 0) {
                result = TransactionResult.INVALID;
            }

            Instant now = Instant.now();
            if (result != TransactionResult.SUCCESS) {
                return new TransactionBuilder()
                        .currency(currency)
                        .target(this)
                        .amount(amount)
                        .timestamp(now)
                        .type(TransactionType.SET)
                        .result(result)
                        .build();
            }

            EconomyTransaction transaction = this.storage.transact(new TransactionRequest(
                    currency,
                    null,
                    this,
                    amount,
                    TransactionType.SET,
                    now
            ));

            if (transaction.successful()) {
                this.balances.put(currency, amount);
            }

            return transaction;
        });
    }

    @Override
    public @NotNull CompletableFuture<EconomyTransaction> reset(@NotNull Currency currency) {
        return Futures.execute(() -> {
            Instant now = Instant.now();
            EconomyTransaction transaction = this.storage.transact(new TransactionRequest(
                    currency,
                    null,
                    this,
                    BigDecimal.ZERO,
                    TransactionType.RESET,
                    now
            ));

            if (transaction.successful()) {
                this.balances.put(currency, transaction.amount());
            }

            return transaction;
        });
    }

    @Override
    public @NotNull CompletableFuture<EconomyTransaction> deposit(@NotNull Currency currency, @NotNull BigDecimal amount) {
        return Futures.execute(() -> {
            Instant now = Instant.now();
            BigDecimal balance = this.balance(currency);

            balance = balance.add(amount);
            if (balance.compareTo(currency.properties().maximum()) > 0) {
                return new TransactionBuilder()
                        .currency(currency)
                        .target(this)
                        .amount(amount)
                        .type(TransactionType.DEPOSIT)
                        .result(TransactionResult.NO_REMAINING_SPACE)
                        .timestamp(now)
                        .build();
            }

            EconomyTransaction result = this.storage.transact(new TransactionRequest(
                    currency,
                    null,
                    this,
                    amount,
                    TransactionType.DEPOSIT,
                    now
            ));

            if (result.successful()) {
                this.balances.put(currency, balance);
            }

            return result;
        });
    }

    @Override
    public @NotNull CompletableFuture<EconomyTransaction> withdraw(@NotNull Currency currency, @NotNull BigDecimal amount) {
        return Futures.execute(() -> {
            Instant now = Instant.now();
            BigDecimal balance = this.balance(currency);

            balance = balance.add(amount);
            if (balance.compareTo(currency.properties().minimum()) < 0) {
                return new TransactionBuilder()
                        .currency(currency)
                        .target(this)
                        .amount(amount)
                        .type(TransactionType.DEPOSIT)
                        .result(TransactionResult.INSUFFICIENT_FUNDS)
                        .timestamp(now)
                        .build();
            }

            EconomyTransaction result = this.storage.transact(new TransactionRequest(
                    currency,
                    null,
                    this,
                    amount,
                    TransactionType.WITHDRAW,
                    now
            ));

            if (result.successful()) {
                this.balances.put(currency, balance);
            }

            return result;
        });
    }

    @Override
    public @NotNull CompletableFuture<EconomyTransaction> transfer(@NotNull Currency currency, @NotNull BigDecimal amount, @NotNull Account to) {
        return Futures.execute(() -> {
            Instant now = Instant.now();
            BigDecimal withdraw = this.balance(currency).subtract(amount);
            BigDecimal deposit = to.balance(currency).add(amount);

            TransactionResult result = TransactionResult.SUCCESS;
            if (withdraw.compareTo(currency.properties().minimum()) < 0) {
                result = TransactionResult.INSUFFICIENT_FUNDS;
            } else if (deposit.compareTo(currency.properties().maximum()) > 0) {
                result = TransactionResult.NO_REMAINING_SPACE;
            }

            if (result != TransactionResult.SUCCESS) {
                return new TransactionBuilder()
                        .currency(currency)
                        .source(this)
                        .target(to)
                        .amount(amount)
                        .type(TransactionType.TRANSFER)
                        .result(result)
                        .timestamp(now)
                        .build();
            }

            EconomyTransaction transaction = this.storage.transact(new TransactionRequest(
                    currency,
                    this,
                    to,
                    amount,
                    TransactionType.TRANSFER,
                    now
            ));

            if (transaction.successful()) {
                this.balances.put(currency, withdraw);
                ((ImpactorAccount) to).balances.put(currency, deposit);
            }

            return transaction;
        });
    }

    @Override
    public CompletableFuture<Set<EconomyTransaction>> transactions(int limit) {
        return Futures.execute(() -> this.storage.transactions(this.owner, null, limit));
    }

    @Override
    public CompletableFuture<Set<EconomyTransaction>> transactions(Currency currency, int limit) {
        return Futures.execute(() -> this.storage.transactions(this.owner, currency, limit));
    }

}