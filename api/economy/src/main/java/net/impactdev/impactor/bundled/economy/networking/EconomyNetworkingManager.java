package net.impactdev.impactor.bundled.economy.networking;

import com.google.common.util.concurrent.ThreadFactoryBuilder;
import net.impactdev.impactor.api.economy.transactions.EconomyTransaction;
import net.impactdev.impactor.bootstrap.PrettyPrinter;
import net.impactdev.impactor.bundled.economy.networking.messages.TransactionMessage;
import net.impactdev.impactor.bundled.economy.transactions.TransactionRequest;
import org.slf4j.Logger;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicReference;

public final class EconomyNetworkingManager {

    private static final ExecutorService NETWORKING = Executors.newFixedThreadPool(4, new ThreadFactoryBuilder()
            .setNameFormat("Impactor - Economy Networking (%d)")
            .setUncaughtExceptionHandler((thread, exception) -> {
                PrettyPrinter printer = new PrettyPrinter();
            })
            .setDaemon(true)
            .build());

    private final EconomyNetworkingService service;
    private final Logger logger;

    public EconomyNetworkingManager(final EconomyNetworkingService service, Logger logger) {
        this.service = service;
        this.logger = logger;
    }

    public CompletableFuture<EconomyTransaction> publish(final TransactionRequest transaction) {
        final TransactionMessage.Request message = TransactionMessage.request(transaction);

        final AtomicReference<TransactionMessage.Response> watcher = new AtomicReference<>();
        return CompletableFuture.supplyAsync(
                () -> {
                    this.logger.debug("Publishing transaction request with ID: {}", message.uuid());
                    this.service.messenger().publish(message);

                    while (watcher.get() == null) {
                        try {
                            Thread.sleep(50);
                        } catch (final InterruptedException e) {
                            ExceptionPrinter.print(e);
                        }
                    }

                    return watcher.get().transaction();
                }, NETWORKING
        );
    }

}
