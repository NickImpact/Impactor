/*
 * This file is part of Impactor, licensed under the MIT License (MIT).
 *
 * Copyright (c) 2018-2022 NickImpact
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

package net.impactdev.impactor.api.platform.events.lifecycle;

import net.impactdev.impactor.api.platform.audience.Server;
import net.impactdev.impactor.api.platform.Platform;
import org.spongepowered.eventgen.annotations.GenerateFactoryMethod;
import org.spongepowered.eventgen.annotations.NoFactoryMethod;

/**
 * Represents an event in which aspects of the server lifecycle occur. For instance, this should include
 * mod construction time, as well as lifecycle instances such as the server starting up and shutting down.
 *
 * @since 6.0.0
 */
@NoFactoryMethod
public interface LifecycleEvent {

    /**
     * Specifies the platform the lifecycle is occurring against. This should typically represent details
     * about the server, such as its mod loader and implementation details.
     *
     * @return The platform of the mod loading instance
     * @since 6.0.0
     */
    Platform platform();

    /**
     * Represents the event where the server has begun starting. At this phase, the server has not been
     * fully opened to the public, but is finalizing startup procedures.
     *
     * <p>This event is typically where you should perform standard pre-init logic that should be complete
     * before the server has been opened.</p>
     *
     * @since 6.0.0
     */
    @GenerateFactoryMethod
    interface ServerStarting extends LifecycleEvent {

        /**
         * A mirror to the server instance.
         *
         * @return The server
         * @since 6.0.0
         */
        Server server();

    }

    /**
     * Represents the event where the server has completed startup. At this point, the server is fully operational.
     * Use this event over starting only when you need to absolutely delay certain startup requirements until
     * the last opportunity.
     *
     * @since 6.0.0
     */
    @GenerateFactoryMethod
    interface ServerStarted extends LifecycleEvent {

        Server server();

    }

    /**
     * Represents the event fired when the server has begun shutting down. This event should be where listeners
     * perform cleanup logic as necessary.
     *
     * @since 6.0.0
     */
    @GenerateFactoryMethod
    interface ServerShuttingDown extends LifecycleEvent {

        /**
         *
         * @return
         * @since 6.0.0
         */
        Server server();

    }
}
