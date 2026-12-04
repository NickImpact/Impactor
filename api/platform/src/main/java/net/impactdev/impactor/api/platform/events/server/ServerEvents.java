package net.impactdev.impactor.api.platform.events.server;

import net.impactdev.impactor.api.core.events.Event;

public final class ServerEvents {

    public static final Event<ServerTickEvent.StartTick> SERVER_TICK_START = Event.create();
    public static final Event<ServerTickEvent.EndTick> SERVER_TICK_END = Event.create();

}
