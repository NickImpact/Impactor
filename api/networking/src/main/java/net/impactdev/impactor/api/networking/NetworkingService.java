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

package net.impactdev.impactor.api.networking;

import net.impactdev.impactor.api.core.Service;
import net.impactdev.impactor.api.networking.messages.Message;
import net.impactdev.impactor.api.networking.messages.MessageConsumer;
import net.impactdev.impactor.api.networking.messages.MessageRegistry;
import net.impactdev.impactor.api.networking.messengers.Messenger;

/**
 * A networking service represents the way aspects of code can communicate across a networking connection.
 *
 * @since 6.0.0
 */
public interface NetworkingService extends Service {

    /**
     * Establishes a registry of messages that this networking service is capable of processing. If a
     * message is received that is not within this registry, it should be ignored by the consumer.
     *
     * @return The registry of messages processed by this networking service.
     * @since 6.0.0
     */
    MessageRegistry registry();

    /**
     * Represents the inbound message processor. This system is responsible for decoding messages
     * as necessary, and invoking the respective {@link Message.Processor} registered for the
     * decoded message.
     *
     * @return The consumer responsible for processing inbound messages.
     * @since 6.0.0
     */
    MessageConsumer consumer();

    /**
     * Indicates the messenger responsible for the publishing of messages across the networking service.
     * Messengers are meant to be message agnostic and do not care what is given to them. Their role is simply
     * to relay any outbound message to the proper channels.
     *
     * @return The networking service's messenger
     * @since 6.0.0
     */
    Messenger messenger();

}
