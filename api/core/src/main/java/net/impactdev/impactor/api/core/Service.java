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

package net.impactdev.impactor.api.core;

import net.kyori.adventure.key.Key;

import java.util.function.Supplier;

/**
 * Represents a typical API entrypoint for most aspects of Impactor's API. Services will be responsible
 * for distributing access to the core functionality of a module.
 *
 * @since 6.0.0
 */
public interface Service {

    /**
     * Responsible for constructing core elements of the service. This is the earliest point in the lifecycle
     * for a service and should be used to perform necessary initialization efforts of the service.
     *
     * @since 6.0.0
     */
    void construct();

    /**
     * Responsible for performing late-init tasks following construction of the service, and ultimately,
     * starting the service.
     *
     * @since 6.0.0
     */
    void start();

    /**
     * Responsible for performing safe cleanup and shutdown of the service.
     *
     * @since 6.0.0
     */
    void shutdown();

    /**
     * A provider of a service.
     *
     * @since 6.0.0
     */
    record Provider<S extends Service>(Key key, Supplier<S> supplier) { }

}
