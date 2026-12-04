package net.impactdev.impactor.api.schedulers.utility;

@FunctionalInterface
public interface ThrowingRunnable {

    void run() throws Exception;

}
