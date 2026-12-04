package net.impactdev.impactor.bundled.economy.transactions;

import net.impactdev.impactor.api.economy.accounts.Account;
import net.impactdev.impactor.api.economy.currency.Currency;
import net.impactdev.impactor.api.economy.transactions.EconomyTransaction;
import net.impactdev.impactor.api.economy.transactions.TransactionResult;
import net.impactdev.impactor.api.economy.transactions.TransactionType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.Optional;
import java.util.UUID;

public final class ImpactorEconomyTransaction implements EconomyTransaction {

    private final UUID uuid;
    private final Currency currency;
    private final @Nullable Account source;
    private final Account target;
    private final BigDecimal amount;
    private final TransactionType type;
    private final TransactionResult result;
    private final Instant timestamp;

    public ImpactorEconomyTransaction(TransactionBuilder builder) {
        this.uuid = builder.uuid;
        this.currency = builder.currency;
        this.source = builder.source;
        this.target = builder.target;
        this.amount = builder.amount;
        this.type = builder.type;
        this.result = builder.result;
        this.timestamp = builder.timestamp;
    }

    @Override
    public @NotNull Currency currency() {
        return this.currency;
    }

    @Override
    public @NotNull Optional<Account> source() {
        return Optional.ofNullable(this.source);
    }

    @Override
    public @NotNull Account target() {
        return this.target;
    }

    @Override
    public @NotNull BigDecimal amount() {
        return this.amount;
    }

    @Override
    public @NotNull TransactionType type() {
        return this.type;
    }

    @Override
    public @NotNull TransactionResult result() {
        return this.result;
    }

    @Override
    public @NotNull Instant timestamp() {
        return this.timestamp;
    }

}
