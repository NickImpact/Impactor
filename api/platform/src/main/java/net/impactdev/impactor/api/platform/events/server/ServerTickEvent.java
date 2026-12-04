package net.impactdev.impactor.api.platform.events.server;

import net.impactdev.impactor.api.platform.audience.Server;
import org.spongepowered.eventgen.annotations.GenerateFactoryMethod;
import org.spongepowered.eventgen.annotations.NoFactoryMethod;

/**
 * Fired when the server is processing a tick. The child interfaces below represent phases of the tick cycle for
 * fine-tuned sequencing.
 *
 * @since 6.0.0
 */
@NoFactoryMethod
public interface ServerTickEvent {

    /**
     * Identifies the server that has started ticking.
     *
     * @return The server that has started ticking
     * @since 6.0.0
     */
    Server server();

    /**
     * Represents the tick that is currently being tracked.
     *
     * @return The tick that is currently being tracked
     * @since 6.0.0
     */
    int tick();

    /**
     * Fired when the server has begun a new tick cycle.
     *
     * @since 6.0.0
     */
    @GenerateFactoryMethod
    interface StartTick extends ServerTickEvent { }

    /**
     * Fired when the server has finished processing a tick cycle.
     *
     * @since 6.0.0
     */
    @GenerateFactoryMethod
    interface EndTick extends ServerTickEvent { }

}
