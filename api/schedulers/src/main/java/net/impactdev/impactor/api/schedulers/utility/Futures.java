package net.impactdev.impactor.api.schedulers.utility;

import net.impactdev.impactor.api.schedulers.SchedulerService;

import java.util.concurrent.Callable;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionException;
import java.util.concurrent.Executor;

public final class Futures {

    public static <T> CompletableFuture<T> execute(Callable<T> callable) {
        var scheduler = SchedulerService.service().require(SchedulerService.ASYNC);
        return execute(scheduler.executor(), callable);
    }

    public static <T> CompletableFuture<T> execute(Executor executor, Callable<T> callable) {
        return CompletableFuture.supplyAsync(() -> {
            try {
                return callable.call();
            } catch (Exception e) {
                throw new CompletionException(e);
            }
        }, executor);
    }

    public static CompletableFuture<Void> execute(ThrowingRunnable runnable) {
        var scheduler = SchedulerService.service().require(SchedulerService.ASYNC);
        return execute(scheduler.executor(), runnable);
    }

    public static CompletableFuture<Void> execute(Executor executor, ThrowingRunnable runnable) {
        return CompletableFuture.runAsync(() -> {
            try {
                runnable.run();
            } catch (Exception e) {
                throw new CompletionException(e);
            }
        }, executor);
    }

}
