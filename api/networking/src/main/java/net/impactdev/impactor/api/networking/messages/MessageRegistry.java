package net.impactdev.impactor.api.networking.messages;

import net.kyori.adventure.key.Key;

import java.util.HashMap;
import java.util.Map;

/**
 *
 *
 * @since 6.0.0
 */
public class MessageRegistry {

    protected final Map<Key, Message.Codec<?>> codecs = new HashMap<>();
    protected final Map<Key, Message.Processor<?>> processors = new HashMap<>();

    /**
     *
     *
     * @param key
     * @return
     * @since 6.0.0
     */
    public Message.Codec<?> codec(Key key) {
        return this.codecs.get(key);
    }

    /**
     *
     *
     * @param key
     * @return
     * @since 6.0.0
     */
    public Message.Processor<?> processor(Key key) {
        return this.processors.get(key);
    }

    /**
     *
     *
     * @since 6.0.0
     */
    public static final class Mutable extends MessageRegistry {

        /**
         *
         *
         * @param key
         * @param codec
         * @param processor
         * @param <M>
         * @since 6.0.0
         */
        public <M extends Message> void register(Key key, Message.Codec<M> codec, Message.Processor<M> processor) {
            this.codecs.put(key, codec);
            this.processors.put(key, processor);
        }

    }

}
