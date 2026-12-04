package net.impactdev.impactor.impl.economy;

import net.impactdev.impactor.api.economy.EconomyService;
import net.impactdev.impactor.api.economy.events.EconomyEvents;
import net.impactdev.impactor.bundled.economy.ImpactorEconomyService;
import net.kyori.adventure.key.Key;
import org.slf4j.Logger;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.function.Supplier;

final class EconomyServiceRegistry {

    private final Logger logger;
    private final Map<Key, Supplier<EconomyService>> registry = new HashMap<>();

    EconomyServiceRegistry(Logger logger) {
        this.logger = logger;
    }

    Set<Key> services() {
        return this.registry.keySet();
    }

    void initialize() {
        EconomyEvents.SUGGEST_ECONOMY_SERVICE.publish(provider -> {
            var manager = EconomyServiceRegistry.this;
            manager.logger.debug("Registering economy service suggestion: {}", provider.key());
            manager.registry.put(provider.key(), provider.supplier());
        });
    }

    EconomyService selectOrDefault(Key target) {
        return Optional.ofNullable(this.registry.get(target))
                .orElse(this.registry.get(ImpactorEconomyService.KEY))
                .get();
    }

}
