package net.impactdev.impactor.api.mail;

import net.impactdev.impactor.api.core.Service;
import net.kyori.adventure.identity.Identity;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 *
 *
 * @since 6.0.0
 */
public interface MailService extends Service {

    /**
     * Fetches the inbox of the target audience member, associated with the given UUID.
     *
     * @param uuid The UUID of the target
     * @return The {@link Inbox} of the target
     * @since 6.0.0
     */
    CompletableFuture<Inbox> inbox(final @NotNull UUID uuid);

    /**
     * Publishes the message to the target
     *
     * @param mail The message to be sent
     * @return
     * @since 6.0.0
     */
    CompletableFuture<Void> send(final @NotNull Identity target, final @NotNull Mail mail);

}
