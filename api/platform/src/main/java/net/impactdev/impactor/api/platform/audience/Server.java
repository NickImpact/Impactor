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

package net.impactdev.impactor.api.platform.audience;

import net.impactdev.impactor.api.platform.metrics.tps.TicksPerSecond;
import net.kyori.adventure.audience.ForwardingAudience;
import net.kyori.adventure.identity.Identified;
import net.kyori.adventure.identity.Identity;
import net.kyori.adventure.pointer.Pointers;
import net.kyori.adventure.pointer.PointersSupplier;
import org.jetbrains.annotations.NotNull;

import java.util.Locale;
import java.util.Optional;
import java.util.UUID;

/**
 * Represents the actual game server. When running on a proxy, this element represents a particular server
 * connected to the overall network, versus the overall proxy.
 *
 * <p>As a forwarding audience, sending messages to the server is capable of alerting all other applicable
 * audience members on the server. By standard definition, this would be for players primarily.</p>
 *
 * @since 6.0.0
 */
public interface Server extends Identified, ForwardingAudience {

    /** Represents the UUID which identifies the server. This is an uuid made up of strictly 0s */
    UUID UUID = new UUID(0, 0);

    /**
     * A {@link PointersSupplier} for the server instance.
     *
     * @since 6.0.0
     */
    PointersSupplier<Server> POINTERS = PointersSupplier.<Server>builder()
            .resolving(Identity.UUID, server -> server.identity().uuid())
            .resolving(Identity.LOCALE, x -> Locale.getDefault())
            .build();

    @Override
    @NotNull
    default Pointers pointers() {
        return POINTERS.view(this);
    }

    /**
     * Schedules the given runnable to the server's main tick loop. This will schedule the task in a blocking
     * manner and must be completed before the server can tick further.
     *
     * @param runnable The blocking task to execute on the server
     * @since 6.0.0
     */
    void schedule(Runnable runnable);

    Optional<TicksPerSecond> ticksPerSecond();

}
