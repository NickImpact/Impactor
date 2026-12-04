package net.impactdev.impactor.api.mail;

import net.kyori.adventure.text.Component;

import java.time.Instant;
import java.util.Optional;
import java.util.UUID;

/**
 *
 *
 * @since 6.0.0
 */
public interface Mail {

    /**
     * Represents the unique identifier of this particular message.
     *
     * @return
     * @since 6.0.0
     */
    UUID uuid();

    /**
     *
     *
     * @return
     * @since 6.0.0
     */
    Optional<UUID> sender();

    /**
     *
     *
     * @return
     * @since 6.0.0
     */
    Component message();

    /**
     *
     *
     * @return
     * @since 6.0.0
     */
    Instant timestamp();

}
