package net.impactdev.impactor.bundled.economy.transactions;

import net.impactdev.impactor.api.economy.transactions.EconomyTransaction;

import java.util.concurrent.CompletableFuture;

@FunctionalInterface
public interface TransactionExecutor {

    CompletableFuture<EconomyTransaction> execute(TransactionRequest request);

}
