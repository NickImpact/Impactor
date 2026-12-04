package net.impactdev.impactor.impl.economy.events;

import net.impactdev.impactor.api.core.Service;
import net.impactdev.impactor.api.economy.EconomyService;
import net.impactdev.impactor.api.economy.events.SuggestEconomyServiceEvent;
import net.kyori.adventure.key.Key;
import org.jetbrains.annotations.NotNull;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.function.Supplier;

public final class SuggestEconomyServiceImpl implements SuggestEconomyServiceEvent {

    private final Supplier<EconomyService> defaultService;
    private final Map<Key, Supplier<EconomyService>> suggestions = new HashMap<>();

    public SuggestEconomyServiceImpl(Supplier<EconomyService> defaultService) {
        this.defaultService = defaultService;
    }

    public EconomyService select(Key target) {
        return Optional.ofNullable(this.suggestions.get(target))
                .map(Supplier::get)
                .orElseGet(this.defaultService);
    }

    @Override
    public void suggest(Service.Provider<EconomyService> provider) {

    }
}
