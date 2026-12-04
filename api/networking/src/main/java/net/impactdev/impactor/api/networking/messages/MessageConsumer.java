package net.impactdev.impactor.api.networking.messages;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import net.impactdev.impactor.api.core.json.GsonOptions;
import net.impactdev.impactor.api.core.utility.ExpiringSet;
import net.impactdev.impactor.api.networking.NetworkingService;
import net.kyori.adventure.key.Key;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;

import java.time.Instant;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import java.util.function.Function;

/**
 *
 *
 * @since 6.0.0
 */
public final class MessageConsumer {

    private final NetworkingService service;
    private final Logger logger;

    private final ExpiringSet<UUID> received = new ExpiringSet<>(2, TimeUnit.MINUTES);

    public MessageConsumer(NetworkingService service, Logger logger) {
        this.service = service;
        this.logger = logger;
    }

    /**
     * Decodes the given payload into a message, such that the payload is in the valid syntax. Then,
     * chains the resulting message into the request for {@link #consume(Message)}.
     *
     * @param payload The payload encoded in JSON representing the incoming message
     * @since 6.0.0
     */
    @SuppressWarnings("PatternValidation")
    public void consume(String payload) {
        Objects.requireNonNull(payload, "Payload cannot be null");
        JsonObject json = GsonOptions.DEFAULT.fromJson(payload, JsonObject.class);

        Key key = this.request(json, "key", element -> Key.key(element.getAsString()));
        UUID uuid = this.request(json, "uuid", element -> UUID.fromString(element.getAsString()));
        Instant timestamp = this.request(json, "timestamp", element -> Instant.parse(element.getAsString()));

        Message.Codec<?> codec = this.service.registry().codec(key);
        if (codec == null) {
            this.logger.warn("Skipping unknown message type: {}", key);
            return;
        }

        Message message = codec.decode(uuid, timestamp, json.getAsJsonObject("content"));
        this.consume(message);
    }

    /**
     * Consumes the incoming message, hitting it's registered {@link Message.Processor} so long
     * as one is actually found. Otherwise, the incoming message is to be ignored from further
     * consumption.
     *
     * @param message The incoming message to attempt to consume
     * @since 6.0.0
     */
    @SuppressWarnings("unchecked")
    public void consume(@NotNull Message message) {
        Objects.requireNonNull(message, "Message cannot be null");
        if (this.received.add(message.uuid())) {
            this.logger.debug("Processing message: {} ({})", message.key(), message.uuid());

            Message.Processor<Message> processor = (Message.Processor<Message>) this.service.registry().processor(message.key());
            processor.process(message);
        }
    }

    private <T> T request(JsonObject json, String key, Function<JsonElement, T> transformer) {
        JsonElement element = json.get(key);
        if (element == null) {
            throw new IllegalArgumentException("JSON lacking requested field: " + key);
        }

        return transformer.apply(element);
    }

}
