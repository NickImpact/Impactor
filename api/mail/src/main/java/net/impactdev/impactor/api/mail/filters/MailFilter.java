package net.impactdev.impactor.api.mail.filters;

import net.impactdev.impactor.api.mail.Mail;
import org.jetbrains.annotations.NotNull;

import java.util.function.Predicate;

/**
 *
 *
 * @since 6.0.0
 */
@FunctionalInterface
public interface MailFilter extends Predicate<Mail> {

    @NotNull
    default MailFilter and(final @NotNull MailFilter other) {
        return mail -> this.test(mail) && other.test(mail);
    }

    @NotNull
    default MailFilter or(final @NotNull MailFilter other) {
        return mail -> this.test(mail) || other.test(mail);
    }

    @NotNull
    default MailFilter negate() {
        return mail -> !this.test(mail);
    }

}
