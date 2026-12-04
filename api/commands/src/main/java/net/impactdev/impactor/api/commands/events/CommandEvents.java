package net.impactdev.impactor.api.commands.events;

import net.impactdev.impactor.api.core.events.Event;

/**
 * A collection of events that are fired in relation to commands.
 *
 * @since 6.0.0
 */
public final class CommandEvents {

    /**
     * @since 6.0.0
     */
    public static final Event<RegisterCommandsEvent> REGISTER_COMMANDS = Event.create();

    /**
     * @since 6.0.0
     */
    public static final Event<RegisterCommandRequirements> REGISTER_REQUIREMENTS = Event.create();


}
