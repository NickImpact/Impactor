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

package net.impactdev.impactor.api.core.events.results;

import com.google.common.collect.ImmutableList;
import net.impactdev.impactor.bootstrap.PrettyPrinter;
import org.jetbrains.annotations.NotNull;

import java.util.List;

public record EventExecution(List<SubscriberExecution> details) implements PrettyPrinter.IPrettyPrintable {

    public EventExecution(List<SubscriberExecution> details) {
        this.details = ImmutableList.copyOf(details);
    }

    /**
     * Tracks a list of exceptions which might have occurred during the event publication.
     * When {@link #successful()}, this should result in an empty list.
     *
     * @return A list of tracked exceptions from the event publication
     * @since 6.0.0
     */
    @Override
    public @NotNull List<SubscriberExecution> details() {
        return this.details;
    }

    /**
     * Specifies if the event publication was successful. Success typically means
     * no exceptions were triggered during the publication and all subscribers were
     * invoked without issue.
     *
     * @return The resulting state of the event
     * @since 6.0.0
     */
    public boolean successful() {
        return this.details()
                .stream()
                .allMatch(e -> e.exception() == null && e.state() == ExecutionResult.Executed);
    }

    /**
     * Raises the batching exception if any subscriptions have been tracked by {@link #details()}.
     *
     * @throws EventExecutionException The global exception wrapping all other exceptions
     * @since 6.0.0
     */
    public void raise() throws EventExecutionException {
        if (!this.successful()) {
            throw new EventExecutionException(this);
        }
    }

    @Override
    public void print(PrettyPrinter printer) {
        printer.table("Subscription", "Result");
        this.details.forEach(e -> {
            printer.tr(e.subscription(), e.state().name());
        });

        if (this.details.stream().anyMatch(e -> e.exception() != null)) {
            printer.newline().add("Caught Exceptions:");

            this.details.stream()
                    .filter(e -> e.exception() != null)
                    .forEach(e -> {
                        printer.add(e.subscription());
                        printer.add(e.exception(), 4);
                    });
        }
    }
}
