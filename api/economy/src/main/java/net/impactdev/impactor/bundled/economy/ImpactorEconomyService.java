package net.impactdev.impactor.bundled.economy;

import net.impactdev.impactor.api.config.KeyedConfiguration;
import net.impactdev.impactor.api.config.adapter.configurate.HoconConfigAdapter;
import net.impactdev.impactor.api.economy.EconomyService;
import net.impactdev.impactor.api.economy.accounts.AccountManager;
import net.impactdev.impactor.api.economy.currency.CurrencyManager;
import net.impactdev.impactor.api.economy.events.EconomyEvents;
import net.impactdev.impactor.api.storage.StorageTypes;
import net.impactdev.impactor.bootstrap.ImpactorBootstrapper;
import net.impactdev.impactor.bootstrap.PrettyPrinter;
import net.impactdev.impactor.bundled.economy.accounts.ImpactorAccountManager;
import net.impactdev.impactor.bundled.economy.currency.ImpactorCurrencyRegistry;
import net.impactdev.impactor.bundled.economy.networking.EconomyNetworkingService;
import net.impactdev.impactor.bundled.economy.storage.EconomyStorage;
import net.impactdev.impactor.bundled.economy.storage.EconomyStorageFactory;
import net.impactdev.impactor.impl.economy.config.EconomyModuleConfigKeys;
import net.kyori.adventure.key.Key;
import org.slf4j.Logger;

public final class ImpactorEconomyService implements EconomyService {

    public static final Key KEY = Key.key("impactor:provided");

    private final Logger logger;

    private final CurrencyManager currencies;
    private final AccountManager accounts;
    private final EconomyStorage storage;
    private final EconomyNetworkingService networking;

    public ImpactorEconomyService(final ImpactorBootstrapper bootstrapper, final Logger logger) {
        this.logger = logger;
        var config = this.config(bootstrapper);

        this.storage = EconomyStorageFactory.create(logger, config, StorageTypes.JSON);
        this.networking = EconomyNetworkingService.create(logger, config);

        this.currencies = new ImpactorCurrencyRegistry(logger, config);
        this.accounts = new ImpactorAccountManager(this.storage, this.networking);
    }

    @Override
    public Key identifier() {
        return KEY;
    }

    @Override
    public CurrencyManager currencies() {
        return this.currencies;
    }

    @Override
    public AccountManager accounts() {
        return this.accounts;
    }

    public EconomyNetworkingService networking() {
        return this.networking;
    }

    private KeyedConfiguration config(final ImpactorBootstrapper bootstrapper) {
        HoconConfigAdapter adapter = new HoconConfigAdapter(
                bootstrapper.configDirectory().resolve("economy").resolve("service.conf"),
                () -> bootstrapper.resource(root -> root.resolve("economy").resolve("service.conf"))
        );

        return KeyedConfiguration.builder()
                .adapter(adapter)
                .keys(EconomyModuleConfigKeys.class)
                .build();
    }

    @Override
    public void construct() {

    }

    @Override
    public void start() {
        var currencies = (CurrencyManager.Mutable) this.currencies;
        EconomyEvents.REGISTER_CURRENCY.publish(currencies::register);
    }

    @Override
    public void shutdown() {
        try {
            this.networking.shutdown();
            this.storage.shutdown();
        } catch (Exception e) {
            var printer = new PrettyPrinter(80);
            printer.bigX().hr();
            printer.title("Failure during Economy Service Shutdown");
            printer.add(e);
        }

    }
}
