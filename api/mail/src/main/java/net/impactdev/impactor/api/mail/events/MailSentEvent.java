package net.impactdev.impactor.api.mail.events;

import net.impactdev.impactor.api.mail.Mail;
import net.kyori.adventure.audience.Audience;
import org.spongepowered.eventgen.annotations.GenerateFactoryMethod;

/**
 *
 *
 * @since 6.0.0
 */
@GenerateFactoryMethod
public interface MailSentEvent {

    /**
     *
     * @return
     * @since 6.0.0
     */
    Audience recipient();

    /**
     *
     * @return
     * @since 6.0.0
     */
    Mail mail();

}
