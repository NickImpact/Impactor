package net.impactdev.impactor.api.schedulers;

import net.impactdev.impactor.bootstrap.logging.ExceptionPrinter;
import net.impactdev.impactor.bootstrap.PrettyPrinter;
import org.checkerframework.checker.index.qual.NonNegative;
import org.jetbrains.annotations.NotNull;

import java.util.Arrays;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.ForkJoinWorkerThread;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Predicate;

final class AsyncScheduler extends Scheduler {

    private static final String THREAD_NAME = "Impactor Scheduler";
    private static final String WORKER_PREFIX = "Impactor Worker - ";
    private static final int PARALLELISM = 8;

    private final SystemLogger logger;
    private final ScheduledThreadPoolExecutor scheduler;
    private final ForkJoinPool worker;

    AsyncScheduler(SystemLogger logger) {
        super(SchedulerService.ASYNC);

        this.logger = logger;
        this.scheduler = new ScheduledThreadPoolExecutor(1, r -> {
            Thread thread = Executors.defaultThreadFactory().newThread(r);
            thread.setName(THREAD_NAME);
            thread.setDaemon(true);

            return thread;
        });
        this.scheduler.setRemoveOnCancelPolicy(true);
        this.scheduler.setExecuteExistingDelayedTasksAfterShutdownPolicy(false);

        this.worker = new ForkJoinPool(PARALLELISM, new WorkerThreadFactory(), new ExceptionHandler(logger), false);
    }

    @Override
    public Executor executor() {
        return this.worker;
    }

    @Override
    public void publish(@NotNull Runnable action) {
        this.worker.execute(action);
    }

    @Override
    public ScheduledTask delayed(@NotNull Runnable action, @NonNegative long delay, @NotNull TimeUnit unit) {
        ScheduledFuture<?> future = this.scheduler.schedule(() -> this.worker.execute(action), delay, unit);
        return () -> future.cancel(false);
    }

    @Override
    public ScheduledTask repeating(@NotNull Runnable action, @NonNegative long interval, @NotNull TimeUnit unit) {
        ScheduledFuture<?> future = this.scheduler.scheduleAtFixedRate(() -> this.worker.execute(action), 0, interval, unit);
        return () -> future.cancel(false);
    }

    @Override
    public ScheduledTask delayedAndRepeating(@NotNull Runnable action, @NonNegative long delay, @NonNegative long interval, @NotNull TimeUnit unit) {
        ScheduledFuture<?> future = this.scheduler.scheduleAtFixedRate(() -> this.worker.execute(action), delay, interval, unit);
        return () -> future.cancel(false);
    }

    @Override
    public void shutdown() {
        this.shutdownWorker();
        this.shutdownScheduler();
    }

    private void shutdownScheduler() {
        this.scheduler.shutdown();
        try {
            if (!this.scheduler.awaitTermination(10, TimeUnit.SECONDS)) {
                this.logger.error("Timed out waiting for the scheduler to terminate, collecting state information...");
                this.reportRunningTasks(thread -> thread.getName().startsWith(THREAD_NAME));
            }
        } catch (InterruptedException e) {
            PrettyPrinter printer = ExceptionPrinter.print(e);
            printer.log(this.logger, LogLevel.ERROR);
        }
    }

    private void shutdownWorker() {
        this.worker.shutdown();
        try {
            if (!this.worker.awaitTermination(10, TimeUnit.SECONDS)) {
                this.logger.error("Timed out waiting for the worker thread pool to terminate, collecting state information...");
                this.reportRunningTasks(thread -> thread.getName().startsWith(WORKER_PREFIX));
            }
        } catch (InterruptedException e) {
            PrettyPrinter printer = ExceptionPrinter.print(e);
            printer.log(this.logger, LogLevel.ERROR);
        }
    }

    private void reportRunningTasks(Predicate<Thread> predicate) {
        Thread.getAllStackTraces().forEach((thread, trace) -> {
            if (predicate.test(thread)) {
                this.logger.warn("Thread {} is blocked, and may be the reason for the slow shutdown!", thread.getName());
                Arrays.stream(trace).forEach(x -> this.logger.warn(x.toString()));
            }
        });
    }

    private static final class WorkerThreadFactory implements ForkJoinPool.ForkJoinWorkerThreadFactory {
        private static final AtomicInteger COUNT = new AtomicInteger(0);

        @Override
        public ForkJoinWorkerThread newThread(ForkJoinPool pool) {
            ForkJoinWorkerThread thread = ForkJoinPool.defaultForkJoinWorkerThreadFactory.newThread(pool);
            thread.setDaemon(true);
            thread.setName(WORKER_PREFIX + COUNT.getAndIncrement());
            thread.setContextClassLoader(AsyncScheduler.class.getClassLoader());
            return thread;
        }
    }

    private record ExceptionHandler(SystemLogger logger) implements Thread.UncaughtExceptionHandler {

        @Override
        public void uncaughtException(Thread t, Throwable e) {
            PrettyPrinter printer = ExceptionPrinter.print(e);
            printer.log(this.logger, LogLevel.ERROR);
        }
    }
}
