package net.impactdev.impactor.modules.text.translations;

import net.kyori.adventure.key.Key;
import net.kyori.adventure.text.minimessage.translation.MiniMessageTranslator;
import org.jspecify.annotations.NonNull;

import java.util.Locale;

public final class MiniTranslator extends MiniMessageTranslator {

    @Override
    public Key name() {
        return null;
    }

    @Override
    protected @NonNull String getMiniMessageString(final @NonNull String key, final @NonNull Locale locale) {
        return "";
    }
}
