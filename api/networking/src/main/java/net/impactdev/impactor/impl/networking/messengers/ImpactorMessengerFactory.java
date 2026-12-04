package net.impactdev.impactor.impl.networking.messengers;

import net.impactdev.impactor.api.networking.messages.MessageConsumer;
import net.impactdev.impactor.api.networking.messengers.Messenger;
import net.impactdev.impactor.api.networking.messengers.MessengerFactory;
import net.impactdev.impactor.api.networking.messengers.RedisConfig;
import net.kyori.adventure.key.Key;
import org.slf4j.Logger;

import java.util.concurrent.Executor;

public record ImpactorMessengerFactory(Logger logger) implements MessengerFactory {
    @Override
    public Messenger self(MessageConsumer consumer) {
        return new SelfMessenger(consumer);
    }

    @Override
    public Messenger redis(MessageConsumer consumer, Key channel, RedisConfig config, Executor executor) {
        return new RedisMessenger(this.logger, consumer, channel, config, executor);
    }
}
