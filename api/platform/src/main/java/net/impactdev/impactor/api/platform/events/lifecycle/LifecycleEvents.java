package net.impactdev.impactor.api.platform.events.lifecycle;

import net.impactdev.impactor.api.core.events.Event;

public final class LifecycleEvents {

    public static final Event<LifecycleEvent.ServerStarting> SERVER_STARTING = Event.create();
    public static final Event<LifecycleEvent.ServerStarted> SERVER_STARTED = Event.create();
    public static final Event<LifecycleEvent.ServerShuttingDown> SERVER_SHUTTING_DOWN = Event.create();

}
