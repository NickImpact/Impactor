package net.impactdev.impactor.translations;

import net.kyori.adventure.key.Key;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.TranslatableComponent;
import net.kyori.adventure.translation.Translator;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

import java.text.MessageFormat;
import java.util.Locale;

public record ImpactorTranslator(TranslationManager manager) implements Translator {

    private static final Key KEY = Key.key("impactor:translator");

    @Override
    public @NonNull Key name() {
        return KEY;
    }

    @Override
    public @Nullable MessageFormat translate(final @NonNull String key, final @NonNull Locale locale) {
        return null;
    }

    @Override
    public @Nullable Component translate(final @NonNull TranslatableComponent component, final @NonNull Locale locale) {

    }
}
