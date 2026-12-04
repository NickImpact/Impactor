package net.impactdev.impactor.impl.networking.messengers;

import net.impactdev.impactor.api.networking.messages.Message;
import net.impactdev.impactor.api.networking.messages.MessageConsumer;
import net.impactdev.impactor.api.networking.messengers.Messenger;
import net.impactdev.impactor.api.networking.messengers.RedisConfig;
import net.impactdev.impactor.impl.networking.util.HostPortMapper;
import net.impactdev.impactor.impl.networking.util.JsonMapper;
import net.kyori.adventure.key.Key;
import org.checkerframework.checker.nullness.qual.MonotonicNonNull;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import redis.clients.jedis.*;

import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.stream.Collectors;

final class RedisMessenger implements Messenger {

    private final Logger logger;
    private final MessageConsumer consumer;

    private final Key channel;
    private final RedisConfig config;
    private final Executor executor;

    private @MonotonicNonNull UnifiedJedis jedis;
    private @MonotonicNonNull Subscriber subscriber;

    public RedisMessenger(Logger logger, MessageConsumer consumer, Key channel, RedisConfig config, Executor executor) {
        this.logger = logger;
        this.consumer = consumer;

        this.channel = channel;
        this.config = config;
        this.executor = executor;

        this.initialize(this.config);
    }

    public void initialize(RedisConfig config) {
        List<String> addresses = config.addresses();
        if (addresses.isEmpty()) {
            throw new RuntimeException("Cannot create redis messenger, no address specified...");
        } else if (addresses.size() == 1) {
            this.initialize(new JedisPooled(parseAddress(addresses.getFirst()), config(config.username(), config.password(), config.ssl())));
        } else {
            Set<HostAndPort> hosts = addresses.stream().map(this::parseAddress).collect(Collectors.toSet());
            this.initialize(new JedisCluster(hosts, config(config.username(), config.password(), config.ssl())));
        }
    }

    private void initialize(UnifiedJedis jedis) {
        this.jedis = jedis;
        this.subscriber = new Subscriber(this);

        this.executor.execute(this.subscriber);
    }

    private HostAndPort parseAddress(String address) {
        var root = HostPortMapper.create(address)
                .requireBracketsForIPv6()
                .withDefaultPort(Protocol.DEFAULT_PORT);

        var host = root.getHost();
        var port = root.getPort();
        return new HostAndPort(host, port);
    }

    private JedisClientConfig config(String username, String password, boolean ssl) {
        return DefaultJedisClientConfig
                .builder()
                .user(username)
                .password(password)
                .ssl(ssl)
                .timeoutMillis(Protocol.DEFAULT_TIMEOUT)
                .build();
    }

    @Override
    public void publish(@NotNull Message message) {
        this.jedis.publish(this.channel.asString(), JsonMapper.NORMAL.toJson(message));
    }

    @Override
    public void shutdown() {
        this.subscriber.shutdown();
        this.jedis.close();
    }

    private final static class Subscriber extends JedisPubSub implements Runnable {
        private static final int RECONNECT_DELAY = 1000;

        private final RedisMessenger messenger;
        private final Key channel;

        private boolean enabled;
        private boolean subscribed;

        private Subscriber(RedisMessenger messenger) {
            this.messenger = messenger;
            this.channel = messenger.channel;
        }

        @Override
        public void onMessage(String channel, String payload) {
            if (!channel.equals(this.channel.asString())) {
                return;
            }

            this.messenger.consumer.consume(payload);
        }

        @Override
        @SuppressWarnings("BusyWait")
        public void run() {
            while (this.enabled && !Thread.interrupted() && this.isRedisAlive()) {
                try {
                    if (this.subscribed) {
                        this.messenger.logger.info("Redis pubsub connection re-established");
                    }

                    this.subscribed = true;

                    var jedis = this.messenger.jedis;
                    jedis.subscribe(this, this.channel.asString());
                } catch (Throwable exception) {
                    if (!this.enabled) {
                        return;
                    }

                    this.messenger.logger.warn("Redis connection dropped. Attempting reconnect in {}s", RECONNECT_DELAY / 1000, exception);
                    try {
                        this.unsubscribe(this.channel.asString());
                    } catch (Exception ignored) {}

                    try {
                        Thread.sleep(RECONNECT_DELAY);
                    } catch (InterruptedException interruption) {
                        Thread.currentThread().interrupt();
                    }
                }
            }
        }

        public void shutdown() {
            this.enabled = false;
            this.unsubscribe(this.channel.asString());
        }

        private boolean isRedisAlive() {
            UnifiedJedis jedis = this.messenger.jedis;

            if (jedis instanceof JedisPooled pooled) {
                return !pooled.getPool().isClosed();
            } else if (jedis instanceof JedisCluster cluster) {
                return !cluster.getClusterNodes().isEmpty();
            } else {
                throw new RuntimeException("Unknown Jedis type: " + jedis.getClass().getName());
            }
        }
    }

}
