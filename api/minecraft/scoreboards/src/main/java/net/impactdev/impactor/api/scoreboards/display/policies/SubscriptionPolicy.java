package net.impactdev.impactor.api.scoreboards.display.policies;

import net.impactdev.impactor.api.core.events.Event;
import net.impactdev.impactor.api.scoreboards.display.UpdatePolicy;

/**
 * Represents an update policy which listens to event updates to invoke updates to the target content.
 *
 * @since 6.0.0
 */
public interface SubscriptionPolicy extends UpdatePolicy {

    /**
     * The event to target with this policy.
     *
     * @return The target event
     * @since 6.0.0
     */
    Event<?> target();

}
