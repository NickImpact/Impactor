package net.impactdev.impactor.impl.economy.config;

import net.impactdev.impactor.api.config.key.ConfigKey;
import net.impactdev.impactor.bundled.economy.ImpactorEconomyService;
import net.kyori.adventure.key.Key;

import static net.impactdev.impactor.api.config.key.ConfigKeyFactory.key;

public final class EconomyModuleConfigKeys {

    @SuppressWarnings("PatternValidation")
    public static final ConfigKey<Key> REQUESTED_SERVICE = key(adapter -> {
        var key = ImpactorEconomyService.KEY;
        var target = adapter.getString("service", key.asString());
        if (Key.parseable(target)) {
            return Key.key(target);
        }

        return ImpactorEconomyService.KEY;
    });

}
