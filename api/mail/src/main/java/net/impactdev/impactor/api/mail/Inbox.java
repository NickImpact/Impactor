package net.impactdev.impactor.api.mail;

import net.impactdev.impactor.api.mail.filters.MailFilter;
import net.kyori.adventure.util.TriState;
import org.jetbrains.annotations.NotNull;

import java.util.concurrent.CompletableFuture;

/**
 *
 *
 * @since 6.0.0
 */
public interface Inbox {

    /**
     *
     *
     * @return
     * @since 6.0.0
     */
    CompletableFuture<Mail> messages();

    /**
     *
     * @param mail
     * @return
     * @since 6.0.0
     */
    CompletableFuture<TriState> delete(final @NotNull Mail mail);

    /**
     *
     * @param filter
     * @return
     * @since 6.0.0
     */
    CompletableFuture<TriState> deleteWhere(final @NotNull MailFilter filter);

    /**
     *
     * @return
     * @since 6.0.0
     */
    CompletableFuture<Void> clear();

}
