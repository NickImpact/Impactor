package net.impactdev.impactor.bundled.economy.networking;

import net.impactdev.impactor.api.config.KeyedConfiguration;
import net.impactdev.impactor.api.economy.events.EconomyEvents;
import net.impactdev.impactor.api.networking.NetworkingService;
import net.impactdev.impactor.api.networking.messages.MessageConsumer;
import net.impactdev.impactor.api.networking.messages.MessageRegistry;
import net.impactdev.impactor.api.networking.messengers.Messenger;
import net.impactdev.impactor.bundled.economy.config.EconomyServiceConfigKeys;
import org.slf4j.Logger;

public final class EconomyNetworkingService implements NetworkingService {

    private final Logger logger;

    private final MessageRegistry.Mutable registry;
    private final MessageConsumer consumer;
    private final Messenger messenger;

    private final EconomyMessages messages;

    private EconomyNetworkingService(Logger logger, final KeyedConfiguration config) {
        this.logger = logger;

        this.registry = new MessageRegistry.Mutable();
        this.consumer = new MessageConsumer(this, logger);
        this.messenger = new EconomyMessengerSelector(this.logger, config).select();

        this.messages = new EconomyMessages(null, config, this.registry);

        EconomyEvents.POST_TRANSACTION.subscribe(event -> {
            // TODO - Publish the transaction across the network
        });
    }

    public static EconomyNetworkingService create(Logger logger, KeyedConfiguration config) {
        Messenger messenger = new EconomyMessengerSelector(logger, config).select();


    }

    @Override
    public MessageRegistry registry() {
        return this.registry;
    }

    @Override
    public MessageConsumer consumer() {
        return this.consumer;
    }

    @Override
    public Messenger messenger() {
        return this.messenger;
    }

    @Override
    public void construct() {}

    @Override
    public void start() {
        this.messages.register();
    }

    @Override
    public void shutdown() {
        this.messenger.shutdown();
    }
}
