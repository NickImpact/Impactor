package net.impactdev.impactor.impl.economy;

import com.google.auto.service.AutoService;
import net.impactdev.impactor.api.commands.events.CommandEvents;
import net.impactdev.impactor.api.config.KeyedConfiguration;
import net.impactdev.impactor.api.config.adapter.ConfigurationAdapters;
import net.impactdev.impactor.api.core.Service;
import net.impactdev.impactor.api.economy.EconomyService;
import net.impactdev.impactor.api.economy.events.EconomyEvents;
import net.impactdev.impactor.api.platform.events.lifecycle.LifecycleEvents;
import net.impactdev.impactor.bootstrap.ImpactorBootstrapper;
import net.impactdev.impactor.bootstrap.ImpactorModule;
import net.impactdev.impactor.bundled.economy.ImpactorEconomyService;
import net.impactdev.impactor.impl.economy.config.EconomyModuleConfigKeys;
import org.checkerframework.checker.nullness.qual.MonotonicNonNull;
import org.jetbrains.annotations.VisibleForTesting;
import org.slf4j.LoggerFactory;

@AutoService(ImpactorModule.class)
public final class EconomyModule extends ImpactorModule {

    @MonotonicNonNull
    private static EconomyService service;
    private final EconomyServiceRegistry registry;

    public EconomyModule(ImpactorBootstrapper bootstrapper) {
        super(bootstrapper, LoggerFactory.getLogger("impactor/economy"));
        this.registry = new EconomyServiceRegistry(this.logger);
    }

    @Override
    public void initialize() {
        this.logger.debug("Initializing economy module...");
        var config = KeyedConfiguration.builder()
                .adapter(ConfigurationAdapters.hocon(
                        this.bootstrapper.configDirectory().resolve("economy").resolve("module.conf"),
                        () -> this.bootstrapper.resource(root -> root.resolve("economy").resolve("module.conf"))
                ))
                .keys(EconomyModuleConfigKeys.class)
                .build();

        EconomyEvents.SUGGEST_ECONOMY_SERVICE.subscribe(event -> event.suggest(new Service.Provider<>(
                ImpactorEconomyService.KEY,
                () -> new ImpactorEconomyService(this.bootstrapper, this.logger)
        )));

        CommandEvents.REGISTER_COMMANDS.subscribe(event -> {
            event.register(new EconomyModuleCommands(this.registry));
            this.initializeService(config);
        });

        LifecycleEvents.SERVER_SHUTTING_DOWN.subscribe(event -> {
            service.shutdown();
        });
    }

    public static EconomyService service() {
        if (service == null) {
            throw new IllegalStateException("Economy service has not yet been selected...");
        }

        return service;
    }

    @VisibleForTesting
    public void initializeService(KeyedConfiguration config) {
        logger.info("Loading economy service...");

        this.registry.initialize();
        var requested = config.get(EconomyModuleConfigKeys.REQUESTED_SERVICE);
        service = this.registry.selectOrDefault(requested);

        logger.info("Economy service selected: {}, initializing now...", service.identifier());

        service.start();
    }
}
