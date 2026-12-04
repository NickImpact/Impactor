package net.impactdev.impactor.hytale;

import com.hypixel.hytale.server.core.universe.Universe;
import net.impactdev.impactor.api.audience.Server;
import net.impactdev.impactor.api.platform.metrics.PerformanceService;
import net.kyori.adventure.audience.Audience;
import org.jetbrains.annotations.NotNull;

public final class HytaleServer implements Server {
    @Override
    public PerformanceService performance() {
        return null;
    }

    @Override
    public void schedule(Runnable runnable) {

    }

    @Override
    public @NotNull Iterable<? extends Audience> audiences() {
        return Universe.get().getPlayers()
                .stream()
                .map(HytalePlayer::new)
                .toList();
    }
}
