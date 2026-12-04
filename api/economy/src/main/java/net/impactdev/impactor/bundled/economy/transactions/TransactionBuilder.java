package net.impactdev.impactor.bundled.economy.transactions;

import net.impactdev.impactor.api.economy.accounts.Account;
import net.impactdev.impactor.api.economy.currency.Currency;
import net.impactdev.impactor.api.economy.transactions.TransactionResult;
import net.impactdev.impactor.api.economy.transactions.TransactionType;
import org.jspecify.annotations.Nullable;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

public final class TransactionBuilder {

    public UUID uuid;
    public Currency currency;
    public @Nullable Account source;
    public Account target;
    public BigDecimal amount;
    public TransactionType type;
    public TransactionResult result;
    public Instant timestamp;

    public TransactionBuilder uuid(UUID uuid) {
        this.uuid = uuid;
        return this;
    }

    public TransactionBuilder currency(Currency currency) {
        this.currency = currency;
        return this;
    }

    public TransactionBuilder source(@Nullable Account source) {
        this.source = source;
        return this;
    }

    public TransactionBuilder target(Account target) {
        this.target = target;
        return this;
    }

    public TransactionBuilder amount(BigDecimal amount) {
        this.amount = amount;
        return this;
    }

    public TransactionBuilder type(TransactionType type) {
        this.type = type;
        return this;
    }

    public TransactionBuilder result(TransactionResult result) {
        this.result = result;
        return this;
    }

    public TransactionBuilder timestamp(Instant timestamp) {
        this.timestamp = timestamp;
        return this;
    }

    public ImpactorEconomyTransaction build() {
        return new ImpactorEconomyTransaction(this);
    }
}
