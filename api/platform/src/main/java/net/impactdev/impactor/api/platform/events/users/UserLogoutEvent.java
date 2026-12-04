package net.impactdev.impactor.api.platform.events.users;

import net.impactdev.impactor.api.platform.audience.User;
import org.spongepowered.eventgen.annotations.GenerateFactoryMethod;

/**
 * Spawned when a user has been marked as logging out of the server.
 *
 * @since 6.0.0
 */
@GenerateFactoryMethod
public interface UserLogoutEvent {

    /**
     * The user that is logging out
     *
     * @return The user logging out
     * @since 6.0.0
     */
    User user();

}
