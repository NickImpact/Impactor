package net.impactdev.impactor.modules.audience;

import net.impactdev.impactor.api.platform.audience.Audiences;
import net.impactdev.impactor.api.platform.audience.Server;
import net.impactdev.impactor.api.platform.audience.User;
import net.impactdev.impactor.api.platform.events.users.UserEvents;
import net.kyori.adventure.audience.Audience;
import net.kyori.adventure.audience.ForwardingAudience;
import net.kyori.adventure.pointer.Pointered;
import net.kyori.adventure.util.TriState;
import org.jetbrains.annotations.NotNull;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import java.util.function.Predicate;

public final class ImpactorAudiences implements Audiences {

    private final Map<UUID, User> users = new HashMap<>();

    public void construct() {
        UserEvents.USER_LOGIN.subscribe(event -> this.users.put(event.user().identity().uuid(), event.user()));
        UserEvents.USER_LOGOUT.subscribe(event -> this.users.remove(event.user().identity().uuid()));
    }

    @Override
    public @NotNull Server server() {
        return null;
    }

    @Override
    public @NotNull Optional<User> user(UUID uuid) {
        return Optional.ofNullable(this.users.get(uuid));
    }

    @Override
    public @NotNull ForwardingAudience online() {
        return Audience.audience(this.users.values());
    }

    @Override
    public @NotNull ForwardingAudience withPermission(@NotNull String permission) {
        return this.users.values().stream()
                .filter(x -> x.hasPermission(permission) == TriState.TRUE)
                .collect(Audience.toAudience());
    }

    @Override
    public @NotNull ForwardingAudience where(Predicate<Pointered> filter) {
        return this.users.values().stream()
                .filter(filter)
                .collect(Audience.toAudience());
    }
}
