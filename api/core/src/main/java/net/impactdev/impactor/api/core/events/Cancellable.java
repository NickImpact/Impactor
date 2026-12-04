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

/**
 * Denotes a type of event which can be canceled from execution. While this will typically prevent most
 * further subscriptions from firing, certain {@link net.impactdev.impactor.api.core.events.config.EventFilter}
 * configurations may allow a subscriber to still execute.
 *
 * @since 6.0.0
 */
public interface Cancellable {

    /**
     * Whether this event has been marked as cancelled.
     *
     * @return The cancellation state of the event
     * @since 6.0.0
     */
    boolean isCancelled();

    /**
     * Sets the cancellation state of this event. Once cancelled, an event should remain canceled.
     *
     * @param cancelled The new cancellation state
     * @since 6.0.0
     */
    void setCancelled(boolean cancelled);

}
