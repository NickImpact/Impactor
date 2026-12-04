package net.impactdev.impactor.api.platform.events.users;

import net.impactdev.impactor.api.platform.audience.User;
import org.spongepowered.eventgen.annotations.GenerateFactoryMethod;

/**
 * Spawned when a user has been marked as logging into the server.
 *
 * @since 6.0.0
 */
@GenerateFactoryMethod
public interface UserLoginEvent {

    /**
     * Specifies the user logging into the server.
     *
     * @return The user logging in
     * @since 6.0.0
     */
    User user();

}
