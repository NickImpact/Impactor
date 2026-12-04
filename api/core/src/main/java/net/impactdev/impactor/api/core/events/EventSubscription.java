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

package net.impactdev.impactor.api.core.events;

import net.impactdev.impactor.api.core.events.config.EventConfig;

/**
 * Represents a subscription to an event. The subscription contains details such as the subscriber and
 * its bound configuration. This also maintains a callback responsible for processing canceled subscriptions.
 *
 * @param <E> The event type
 * @since 6.0.0
 */
public sealed interface EventSubscription<E> permits EventSubscriptionImpl {

    /**
     * Provides a reference to the subscriber that'll be fired on event execution.
     *
     * @return The subscriber owned by this subscription
     * @since 6.0.0
     */
    EventSubscriber<? super E> subscriber();

    /**
     * The config for the subscription. Details subscription priority and an application filter.
     *
     * @return The subscription configuration
     * @since 6.0.0
     */
    EventConfig<E> config();

    /**
     * Releases the subscription from the event it's registered to.
     *
     * @since 6.0.0
     */
    void release();

}
