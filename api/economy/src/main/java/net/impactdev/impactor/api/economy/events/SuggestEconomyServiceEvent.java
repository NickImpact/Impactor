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

package net.impactdev.impactor.api.economy.events;

import net.impactdev.impactor.api.core.Service;
import net.impactdev.impactor.api.economy.EconomyService;
import net.kyori.adventure.key.Key;
import org.jetbrains.annotations.NotNull;
import org.spongepowered.eventgen.annotations.NoFactoryMethod;

import java.util.function.Supplier;

/**
 * Provides a means of supplying a custom economy service that a user might be able to use for
 * their desires. Mods/Plugins which wish to have custom implementations should provide such via
 * {@link #suggest(Service.Provider)}, making sure to supply the source
 * identifier as desired. This identifier is what the end user will use to identify your service
 * for selection.
 *
 * <p>As your service might not be selected, the suggestion is to be provided via a {@link Supplier}.
 * This helps ensure critical resources your service might require are not initialized and then
 * forgotten in memory. However, for this to be properly effective, you should ensure the actual
 * creation of the service is within the supplier.</p>
 *
 * @since 6.0.0
 */
@NoFactoryMethod
public interface SuggestEconomyServiceEvent {

    /**
     * Suggests an economy service using the given identifier. As your service might not be selected, the service
     * is bound through a supplier responsible for actually creating the service.
     *
     * @param provider The provider responsible for creating the economy service if selected
     * @since 6.0.0
     */
    void suggest(final Service.Provider<EconomyService> provider);

}
