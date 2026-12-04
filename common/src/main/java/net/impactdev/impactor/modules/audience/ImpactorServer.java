package net.impactdev.impactor.modules.audience;

import net.impactdev.impactor.api.platform.audience.Audiences;
import net.impactdev.impactor.api.platform.audience.Server;
import net.impactdev.impactor.api.schedulers.SchedulerService;
import net.kyori.adventure.audience.Audience;
import net.kyori.adventure.identity.Identity;
import net.kyori.adventure.key.Key;
import org.jspecify.annotations.NonNull;

public class ImpactorServer implements Server {

    public static final Server INSTANCE = new ImpactorServer();

    private final Identity identity = Identity.nil();

    @Override
    public @NonNull Identity identity() {
        return this.identity;
    }

    @Override
    public @NonNull Iterable<? extends Audience> audiences() {
        return Audiences.audiences().server().audiences();
    }

    @Override
    public void schedule(Runnable runnable) {
        var scheduler = SchedulerService.service().require(Key.key("impactor:sync"));
        scheduler.publish(runnable);
    }

}
