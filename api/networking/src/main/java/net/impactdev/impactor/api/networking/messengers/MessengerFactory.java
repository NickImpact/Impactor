package net.impactdev.impactor.api.networking.messengers;

import net.impactdev.impactor.api.networking.messages.MessageConsumer;
import net.impactdev.impactor.impl.networking.NetworkingModule;
import net.kyori.adventure.key.Key;

import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

/**
 *
 *
 * @since 6.0.0
 */
public interface MessengerFactory {

    /**
     *
     * @return
     * @since 6.0.0
     */
    static MessengerFactory instance() {
        return NetworkingModule.getMessengerFactory();
    }

    /**
     * Represents a messenger which does not attempt to send messages across any type of network
     * and instead instantly relays messages to the consumer for the networking service. Use this
     * messenger if no networking is expected for the implementation.
     *
     * @return A messenger which makes no attempt to send messages to an external processor
     * @since 6.0.0
     */
    Messenger self(MessageConsumer consumer);

    /**
     * Creates a messenger backed by Redis, using the provided configuration to process and handle
     * dispatching of messages.
     *
     * @param consumer The consumer for incoming messages
     * @param channel The channel the messenger should use for processing messages
     * @param config The config for the redis connection
     * @return A messenger backed by redis, focused on the provided channel
     * @since 6.0.0
     */
    default Messenger redis(MessageConsumer consumer, Key channel, RedisConfig config) {
        return this.redis(consumer, channel, config, Executors.newSingleThreadExecutor());
    }

    /**
     * Creates a messenger backed by Redis, using the provided configuration to process and handle
     * dispatching of messages.
     *
     * @param consumer The consumer for incoming messages
     * @param channel The channel the messenger should use for processing messages
     * @param config The config for the redis connection
     * @param executor The executor to use for the redis subscription
     * @return A messenger backed by redis, focused on the provided channel
     * @since 6.0.0
     */
    Messenger redis(MessageConsumer consumer, Key channel, RedisConfig config, Executor executor);

}
