package net.impactdev.impactor.api.text.placeholders.events;

import net.impactdev.impactor.api.core.events.Event;

public final class PlaceholderServiceEvents {

    /**
     * @since 6.0.0
     */
    public static final Event<RegisterPlaceholdersEvent> REGISTER_PLACEHOLDERS = Event.create();

    /**
     * @since 6.0.0
     */
    public static final Event<RegisterComponentModifiersEvent> REGISTER_MODIFIERS = Event.create();

}
