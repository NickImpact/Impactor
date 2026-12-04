package net.impactdev.impactor.modules.text.translations;

import net.impactdev.impactor.translations.TranslationManager;
import net.kyori.adventure.audience.Audience;
import net.kyori.adventure.pointer.Pointers;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.jetbrains.annotations.NotNull;

import java.util.Locale;

import static net.kyori.adventure.identity.Identity.LOCALE;

public record ImpactorTranslationResolver(ImpactorTranslationManager manager, String key) implements TranslationResolver {

    @Override
    public void send(@NotNull Audience audience, @NotNull Pointers context) {
        Locale target = audience.getOrDefault(LOCALE, this.manager.defaultLocale());
        net.impactdev.impactor.api.text.translations.Translation translation = this.translation(target);
        if (translation == null) {
            audience.sendMessage(Component.text("Invalid translation: ").color(NamedTextColor.GRAY).append(Component.text(this.key).color(NamedTextColor.RED)));
            return;
        }

        translation.send(this.manager.processor(), audience, context);
    }

    private net.impactdev.impactor.api.text.translations.Translation translation(final @NotNull Locale locale) {
        return this.manager.fetch(locale).translation(this.key);
    }

    public static final class Factory implements TranslationResolver.Factory {

        @Override
        public TranslationResolver create(@NotNull TranslationManager manager, @NotNull String key) {
            return new ImpactorTranslationResolver((ImpactorTranslationManager) manager, key);
        }
    }
}
