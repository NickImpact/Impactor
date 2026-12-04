package net.impactdev.impactor.translations;

import com.github.benmanes.caffeine.cache.Cache;
import com.github.benmanes.caffeine.cache.Caffeine;
import net.impactdev.impactor.api.core.collections.LoadingMap;
import net.impactdev.impactor.api.text.translations.Translation;
import org.jetbrains.annotations.NotNull;

import java.nio.file.Paths;
import java.util.Locale;

public interface Translations {

    TranslationManager MANAGER = TranslationManager.builder()
            .baseLocale(Locale.US)
            .repository(new ImpactorTranslationRepository())
            .installed(Paths.get("config").resolve("impactor").resolve("translations"))
            .bundled(Locale.US, () -> ResourceFetcher.resource(root -> root.resolve("translations").resolve("en_us.json")))
            .build();

    Cache<String, Translation> REGISTERED = Caffeine.newBuilder().build(key -> Translation.create(MANAGER, key));

    Translation TRANSLATIONS_INSTALLING = create("translations.installing");
    TranslationResolver TRANSLATIONS_INSTALLING_LANGUAGE = create("translations.installing-language");
    TranslationResolver TRANSLATIONS_INSTALL_COMPLETE = create("translations.install-complete");
    TranslationResolver TRANSLATIONS_INSTALL_FAILED = create("translations.install-failed");

    TranslationResolver ECONOMY_BALANCE = create("economy.balance");

    TranslationResolver COMMANDS_CONFIRMATION_REQUIRED = create("commands.confirmation.required");
    TranslationResolver COMMANDS_CONFIRMATION_NONE = create("commands.confirmation.no-pending");

    static Translation create(final @NotNull String key) {
        return REGISTERED.get(key);
    }

}
