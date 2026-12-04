package net.impactdev.impactor.api.schedulers;

import net.impactdev.impactor.api.core.Service;
import net.kyori.adventure.key.Key;

import java.util.Optional;

/**
 * The front-facing interface for schedulers.
 *
 * @since 6.0.0
 */
public sealed interface SchedulerService extends Service permits SchedulerService.Mutable, SchedulerServiceImpl {

    /**
     * A key for the provided async scheduler. This scheduler will fire off all game threads and is not-safe
     * for certain world-based interactions.
     *
     * @since 6.0.0
     */
    Key ASYNC = Key.key("impactor", "schedulers/async");

    /**
     * Returns the singleton instance of the scheduler registry.
     *
     * @return The scheduler registry
     * @since 6.0.0
     */
    static SchedulerService service() {
        return SchedulerModule.service();
    }

    /**
     * Requests a scheduler from the registry. Unlike {@link #require(Key)}, this method will fail safely
     * and simply return an empty optional if no scheduler exists for the requested key.
     *
     * @param key The key of the target scheduler
     * @return An {@link Optional Optionally} wrapped {@link Scheduler}, if one exists
     * @since 6.0.0
     */
    Optional<Scheduler> request(Key key);

    /**
     * Requires a scheduler from the registry by the given key. If one does not exist, an exception
     * will be raised accordingly.
     *
     * @param key The key of the scheduler
     * @return The target scheduler
     * @throws IllegalArgumentException If no scheduler exists for the given key
     * @since 6.0.0
     */
    default Scheduler require(Key key) {
        return this.request(key).orElseThrow(() -> new IllegalArgumentException("No scheduler exists for key: " + key));
    }

    sealed interface Mutable extends SchedulerService permits SchedulerServiceImpl {
        /**
         * Registers a new scheduler for global visibility.
         *
         * @param scheduler The scheduler to register
         * @since 6.0.0
         */
        void register(Scheduler scheduler);
    }

}
