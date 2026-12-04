package net.impactdev.impactor.bundled.economy.currency;

import net.impactdev.impactor.api.config.KeyedConfiguration;
import net.impactdev.impactor.api.economy.currency.Currency;
import net.impactdev.impactor.api.economy.currency.CurrencyManager;
import net.impactdev.impactor.api.economy.events.EconomyEvents;
import net.impactdev.impactor.bundled.economy.config.EconomyServiceConfigKeys;
import net.kyori.adventure.key.Key;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;

import java.util.*;

public final class ImpactorCurrencyRegistry implements CurrencyManager.Mutable {

    private final Currency primary;
    private final Map<Key, Currency> currencies = new HashMap<>();

    public ImpactorCurrencyRegistry(Logger logger, KeyedConfiguration config) {
        EconomyEvents.REGISTER_CURRENCY.publish(this::register);
        var primary = config.get(EconomyServiceConfigKeys.PRIMARY_CURRENCY);
        this.primary = this.currency(primary).orElseThrow();
    }

    @Override
    public @NotNull Currency primary() {
        return this.primary;
    }

    @Override
    public Optional<Currency> currency(Key key) {
        return Optional.ofNullable(this.currencies.get(key));
    }

    @Override
    public Set<Currency> registered() {
        return Set.of();
    }

    @Override
    public boolean register(Currency currency) {
        return this.currencies.putIfAbsent(currency.key(), currency) == null;
    }

    @Override
    public @NotNull Iterator<Currency> iterator() {
        return this.registered().iterator();
    }
}
