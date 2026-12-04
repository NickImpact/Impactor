package net.impactdev.impactor.hytale;

import com.hypixel.hytale.logger.HytaleLogger;
import net.impactdev.impactor.api.core.logging.SystemLogger;
import org.jetbrains.annotations.NotNull;

public record HytaleSystemLogger(HytaleLogger delegate) implements SystemLogger {

    @Override
    public void trace(@NotNull String message, @NotNull Object... args) {
        this.delegate.atFine().log(String.format(message, args));
    }

    @Override
    public void debug(@NotNull String message, @NotNull Object... args) {
        this.trace(message, args);
    }

    @Override
    public void info(@NotNull String message, @NotNull Object... args) {
        this.delegate.atInfo().log(String.format(message, args));
    }

    @Override
    public void warn(@NotNull String message, @NotNull Object... args) {
        this.delegate.atWarning().log(String.format(message, args));
    }

    @Override
    public void warn(@NotNull Throwable throwable, @NotNull String message, @NotNull Object... args) {
        this.delegate.atWarning().withCause(throwable).log(String.format(message, args));
    }

    @Override
    public void error(@NotNull String message, @NotNull Object... args) {
        this.delegate.atSevere().log(String.format(message, args));
    }

    @Override
    public void error(@NotNull Throwable throwable, @NotNull String message, @NotNull Object... args) {
        this.delegate.atSevere().withCause(throwable).log(String.format(message, args));
    }

    @Override
    public void fatal(@NotNull String message, @NotNull Object... args) {
        this.error(message, args);
    }

    @Override
    public void fatal(@NotNull String message, @NotNull Throwable throwable, @NotNull Object... args) {
        this.error(message, throwable, args);
    }

}
