package net.impactdev.impactor.api.schedulers;

import com.google.auto.service.AutoService;
import jakarta.inject.Inject;
import net.impactdev.impactor.api.schedulers.events.RegisterSchedulerEvent;
import net.impactdev.impactor.api.schedulers.events.SchedulerEvents;
import net.impactdev.impactor.bootstrap.ImpactorModule;
import net.kyori.adventure.key.Key;
import org.checkerframework.checker.nullness.qual.MonotonicNonNull;

@AutoService(ImpactorModule.class)
public final class SchedulerModule implements ImpactorModule {

    @Inject
    @MonotonicNonNull
    private SystemLogger logger;

    private static final SchedulerServiceImpl service = new SchedulerServiceImpl();

    @Override
    public Key key() {
        return Key.key("impactor:schedulers");
    }

    @Override
    public void initialize() {
        SchedulerEvents.REGISTER_SCHEDULER.subscribe(event -> event.register(new AsyncScheduler(this.logger)));
        SchedulerEvents.REGISTER_SCHEDULER.publish(new RegisterSchedulerEvent(service::register));
    }

    @Override
    public void shutdown() {}

    public static SchedulerService service() {
        return service;
    }

}
