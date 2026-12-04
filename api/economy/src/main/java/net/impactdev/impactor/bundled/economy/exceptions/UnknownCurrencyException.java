package net.impactdev.impactor.bundled.economy.exceptions;

import net.impactdev.impactor.api.economy.currency.Currency;

public final class UnknownCurrencyException extends RuntimeException {

    private final Currency currency;

    public UnknownCurrencyException(Currency currency) {
        super("Unknown currency: " + currency.key());
        this.currency = currency;
    }

    public Currency currency() {
        return this.currency;
    }

}
