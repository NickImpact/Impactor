package net.impactdev.impactor.api.scoreboards.display.policies;

import net.impactdev.impactor.api.schedulers.Scheduler;
import net.impactdev.impactor.api.scoreboards.display.UpdatePolicy;

import java.util.Optional;
import java.util.concurrent.TimeUnit;

/**
 * A policy which is responsible for updating scoreboard contents over time. Depending on the setup, a line
 * could only update once after a delay, update on an interval, or inherit both parameters to represent
 * a delayed start followed by the interval.
 *
 * <p>This policy is also capable of selecting a scheduler to run against. For example, Impactor will provide
 * both a main-threaded scheduler and an asynchronous executor. Based on the content being updated, the chosen
 * scheduler might not be capable of performing a task (ex: Using an async scheduler to work against non-thread
 * safe entities)</p>
 *
 * @since 6.0.0
 */
public interface ScheduledPolicy extends UpdatePolicy {

    /**
     *
     * @return
     * @since 6.0.0
     */
    Scheduler scheduler();

    /**
     *
     * @return
     * @since 6.0.0
     */
    Optional<Period> delay();

    /**
     *
     * @return
     * @since 6.0.0
     */
    Optional<Period> interval();

    /**
     * A period of time, marked by a {@link TimeUnit} to clarify the value of {@link #timespan}
     *
     * @param timespan The amount of time
     * @param unit The unit representing the time
     * @since 6.0.0
     */
    record Period(long timespan, TimeUnit unit) {}

    /**
     *
     * @since 6.0.0
     */
    interface Builder {

        /**
         * @param scheduler
         * @return
         * @since 6.0.0
         */
        Builder scheduler(Scheduler scheduler);

        /**
         *
         * @param period
         * @return
         * @since 6.0.0
         */
        Builder delay(Period period);

        /**
         *
         * @param period
         * @return
         * @since 6.0.0
         */
        Builder interval(Period period);

        /**
         *
         * @return
         * @since 6.0.0
         */
        ScheduledPolicy build();

    }

}
