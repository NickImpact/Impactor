package net.impactdev.impactor.impl.networking.messengers;

import net.impactdev.impactor.api.networking.messages.Message;
import net.impactdev.impactor.api.networking.messages.MessageConsumer;
import net.impactdev.impactor.api.networking.messengers.Messenger;
import org.jetbrains.annotations.NotNull;

record SelfMessenger(MessageConsumer consumer) implements Messenger {

    @Override
    public void publish(@NotNull Message message) {
        this.consumer.consume(message);
    }

}
