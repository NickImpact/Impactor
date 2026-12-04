package net.impactdev.impactor.impl.economy.events;

import net.impactdev.impactor.api.economy.currency.Currency;
import net.impactdev.impactor.api.economy.currency.CurrencyManager;
import net.impactdev.impactor.api.economy.events.RegisterCurrencyEvent;

public record RegisterCurrencyEventImpl(CurrencyManager.Mutable registry) implements RegisterCurrencyEvent {
    @Override
    public void register(Currency currency) {

    }
}
