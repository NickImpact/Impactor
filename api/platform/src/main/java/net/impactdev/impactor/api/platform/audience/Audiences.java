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

import net.kyori.adventure.audience.Audience;
import net.kyori.adventure.audience.ForwardingAudience;
import net.kyori.adventure.pointer.Pointered;
import org.jetbrains.annotations.NotNull;

import java.util.Optional;
import java.util.UUID;
import java.util.function.Predicate;

/**
 * An {@link Audience} provider, representing a means of obtaining {@link Audience Audiences} or
 * {@link ForwardingAudience ForwardingAudiences} as applicable.
 *
 * @since 6.0.0
 */
public interface Audiences {

    static Audiences audiences() {
        return Impactor.registry().require(Audiences.class);
    }

    /**
     * Gets an {@link Audience} which targets the entire server. This includes players as well as the
     * general system, when available.
     *
     * @return An audience representing the overall server
     * @since 6.0.0
     */
    @NotNull
    Server server();

    /**
     * Gets a {@link User} bound by the given UUID.
     *
     * @param uuid The target uuid
     * @return The target user, or {@link Optional#empty()} if none is found
     * @since 6.0.0
     */
    @NotNull
    Optional<User> user(UUID uuid);

    /**
     * Gets an {@link Audience} with a general collection of all online players currently on the server.
     *
     * @return An audience representing all online players
     * @since 6.0.0
     */
    @NotNull
    ForwardingAudience online();

    /**
     * Gets an {@link Audience} built of online players who all have the given permission.
     *
     * @param permission The permission to query
     * @return An audience representing online players with the given permission
     * @since 6.0.0
     */
    @NotNull
    ForwardingAudience withPermission(final @NotNull String permission);

    /**
     * Computes a {@link ForwardingAudience} which meets the given criteria as specified by the
     * filter predicate.
     *
     * @param filter The filter predicate
     * @return The computed forwarding audience
     * @since 6.0.0
     */
    @NotNull
    ForwardingAudience where(final Predicate<Pointered> filter);

}
