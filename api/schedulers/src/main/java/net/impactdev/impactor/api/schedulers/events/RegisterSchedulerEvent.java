package net.impactdev.impactor.api.schedulers.events;

import net.impactdev.impactor.api.schedulers.Scheduler;

import java.util.function.Consumer;

public final class RegisterSchedulerEvent {

    private final Consumer<Scheduler> consumer;

    public RegisterSchedulerEvent(Consumer<Scheduler> consumer) {
        this.consumer = consumer;
    }

    public RegisterSchedulerEvent register(Scheduler scheduler) {
        this.consumer.accept(scheduler);
        return this;
    }

}
