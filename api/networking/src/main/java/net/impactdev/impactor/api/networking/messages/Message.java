/*
 * This file is part of Impactor, licensed under the MIT License (MIT).
 *
 * Copyright (c) 2018-2022 NickImpact
 *
 * Permission is hereby granted, free of charge, to any person obtaining a copy
 * of this software and associated documentation files (the "Software"), to deal
 * in the Software without restriction, including without limitation the rights
 * to use, copy, modify, merge, publish, distribute, sublicense, and/or sell
 * copies of the Software, and to permit persons to whom the Software is
 * furnished to do so, subject to the following conditions:
 *
 * The above copyright notice and this permission notice shall be included in
 * all copies or substantial portions of the Software.
 *
 * THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR
 * IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY,
 * FITNESS FOR A PARTICULAR PURPOSE AND NONINFRINGEMENT. IN NO EVENT SHALL THE
 * AUTHORS OR COPYRIGHT HOLDERS BE LIABLE FOR ANY CLAIM, DAMAGES OR OTHER
 * LIABILITY, WHETHER IN AN ACTION OF CONTRACT, TORT OR OTHERWISE, ARISING FROM,
 * OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS IN
 * THE SOFTWARE.
 *
 */

package net.impactdev.impactor.api.networking.messages;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import net.impactdev.impactor.api.core.json.JObject;
import net.impactdev.impactor.bootstrap.PrettyPrinter;
import net.impactdev.impactor.api.networking.messengers.Messenger;
import net.kyori.adventure.key.Key;
import org.jetbrains.annotations.NotNull;

import java.time.Instant;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.function.Function;

/**
 * Represents a message that can be sent via a {@link Messenger}. Messages are expected
 * to be identifiable via a unique ID, allowing instances to ensure that an incoming
 * message hasn't yet already been received.
 *
 * @since 6.0.0
 */
public interface Message extends PrettyPrinter.IPrettyPrintable {

    /**
     * Specifies the unique ID associated with this message.
     *
     * <p>This ID helps to ensure that a receiver does not process the same message twice.</p>
     *
     * @return The unique ID of this message
     * @since 6.0.0
     */
    @NotNull UUID uuid();

    /**
     * Specifies an identifying key that denotes the type of message being handled to processors.
     *
     * @return The key indicating the type of message being relayed
     * @since 6.0.0
     */
    @NotNull Key key();

    /**
     * Indicates when this message was created.
     *
     * @return The timestamp of when this message was created
     * @since 6.0.0
     */
    @NotNull Instant timestamp();

    /**
     * Represents a special type of message meant to be sent in response to another message. The message
     * should always indicate which request spawned the particular message to ensure proper message flow.
     *
     * @since 6.0.0
     */
    interface Response extends Message {

        /**
         * Represents the unique ID of the request this response was generated for.
         *
         * @return The unique ID of the request
         * @since 6.0.0
         */
        UUID request();

    }

    /**
     * Responsible for processing an incoming message as it has been received by the established
     * {@link MessageConsumer}.
     *
     * @param <M> The type of message being processed
     * @since 6.0.0
     */
    @FunctionalInterface
    interface Processor<M extends Message> {

        /**
         * Responsible for processing a message as provided by the incoming message consumer.
         *
         * @param message The message to process
         * @since 6.0.0
         */
        void process(@NotNull M message);
    }

    /**
     *
     *
     * @param <M>
     * @since 6.0.0
     */
    abstract class Codec<M extends Message> {

        /**
         *
         * @param decoded
         * @return
         * @since 6.0.0
         */
        public @NotNull JsonElement encode(@NotNull M decoded) {
            var json = new JObject()
                    .add("key", decoded.key().asString())
                    .add("uuid", decoded.uuid().toString())
                    .add("timestamp", decoded.timestamp().toString());

            if (decoded instanceof Response response) {
                json.add("", response.request().toString());
            }

            return json.add("payload", this.encode$payload(decoded)).toJson();
        }

        /**
         *
         * @param payload
         * @return
         * @since 6.0.0
         */
        protected abstract @NotNull JsonElement encode$payload(@NotNull M payload);

        /**
         *
         * @param uuid
         * @param timestamp
         * @param payload
         * @return
         * @since 6.0.0
         */
        public abstract @NotNull M decode(UUID uuid, Instant timestamp, @NotNull JsonObject payload);

        /**
         *
         * @param payload
         * @param key
         * @param transformer
         * @return
         * @param <T>
         * @since 6.0.0
         */
        protected <T> T decode$element(JsonObject payload, String key, Function<JsonElement, T> transformer) {
            var element = payload.get(key);
            if (element == null) {
                throw new IllegalArgumentException("JSON lacking requested field: " + key);
            }

            return transformer.apply(element);
        }
    }

}
