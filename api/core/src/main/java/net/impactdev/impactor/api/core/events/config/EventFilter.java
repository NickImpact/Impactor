/*
 * This file is part of Impactor, licensed under the MIT License (MIT).
 *
 * Copyright (c) 2018-2025 NickImpact
 *
 * Permission is hereby granted, free of charge, to any person obtaining a copy
 * of this software and associated documentation files (the "Software"), to deal
 * in the Software without restriction, including without limitation the rights
 * to use, copy, modify, merge, publish, distribute, sublicense, and/or sell
 * copies of the Software, and to permit persons to whom the Software is
 * furnished to do so, subject to the following conditions:
 *
 * The above copyright notice and this permission notice shall be included in
 * all copies or substantial portions of the Software.
 *
 * THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR
 * IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY,
 * FITNESS FOR A PARTICULAR PURPOSE AND NONINFRINGEMENT. IN NO EVENT SHALL THE
 * AUTHORS OR COPYRIGHT HOLDERS BE LIABLE FOR ANY CLAIM, DAMAGES OR OTHER
 * LIABILITY, WHETHER IN AN ACTION OF CONTRACT, TORT OR OTHERWISE, ARISING FROM,
 * OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS IN
 * THE SOFTWARE.
 *
 */

package net.impactdev.impactor.api.core.events.config;

import net.impactdev.impactor.api.core.events.Cancellable;
import org.jetbrains.annotations.NotNull;

/**
 * Represents a filter which executes prior to subscriber invocation. If a filter determines that an event
 * does not pass the conditions required by the subscriber, the subscriber will be skipped and ignored.
 *
 * @since 6.0.0
 */
@FunctionalInterface
public interface EventFilter<E> {

    /**
     * Specifies a filter which simply allows all incoming invocations to be permitted, regardless of event state
     *
     * @return A permits all event filter
     * @param <E> The event type
     * @since 6.0.0
     */
    static <E> EventFilter<E> always() {
        return event -> true;
    }

    /**
     * Specifies a filter which does not allow subscriber invocation if the incoming event is cancelable and has
     * been canceled.
     *
     * @return A filter canceling execution on canceled events
     * @param <E> The event type
     * @since 6.0.0
     */
    static <E> EventFilter<E> notIfCancelled() {
        return event -> {
            if(event instanceof Cancellable cancelable) {
                return !cancelable.isCancelled();
            }

            return true;
        };
    }

    /**
     * Runs the filter against the event. If false, the event processor will ignore the subscriber and continue
     * forward.
     *
     * @param event The published event
     * @return <code>true</code> if the subscriber should be invoked, <code>false</code> otherwise
     * @since 6.0.0
     */
    boolean accepts(final @NotNull E event);

}
