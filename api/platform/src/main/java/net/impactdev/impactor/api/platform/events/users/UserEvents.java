package net.impactdev.impactor.api.platform.events.users;

import net.impactdev.impactor.api.core.events.Event;

public final class UserEvents {

    public static final Event<UserLoginEvent> USER_LOGIN = Event.create();

    public static final Event<UserLogoutEvent> USER_LOGOUT = Event.create();

}
