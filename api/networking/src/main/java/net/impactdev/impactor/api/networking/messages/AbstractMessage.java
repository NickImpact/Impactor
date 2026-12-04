package net.impactdev.impactor.api.networking.messages;

import net.impactdev.impactor.bootstrap.PrettyPrinter;
import net.kyori.adventure.key.Key;
import org.jetbrains.annotations.NotNull;

import java.time.Instant;
import java.util.UUID;

public abstract class AbstractMessage implements Message {

    private final Key key;
    private final UUID uuid;
    private final Instant timestamp;

    protected AbstractMessage(Key key, UUID uuid) {
        this.key = key;
        this.uuid = uuid;

        this.timestamp = Instant.now();
    }

    @Override
    public @NotNull Key key() {
        return this.key;
    }

    @Override
    public @NotNull UUID uuid() {
        return this.uuid;
    }

    @Override
    public @NotNull Instant timestamp() {
        return this.timestamp;
    }

    @Override
    public void print(PrettyPrinter printer) {
        printer.kv("Message", this.key);
        printer.kv("UUID", this.uuid);
        printer.kv("Timestamp", this.timestamp);
    }
}
