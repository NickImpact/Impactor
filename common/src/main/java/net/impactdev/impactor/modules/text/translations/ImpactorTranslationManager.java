package net.impactdev.impactor.modules.text.translations;

import com.github.benmanes.caffeine.cache.Cache;
import com.github.benmanes.caffeine.cache.Caffeine;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.Maps;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonObject;
import net.impactdev.impactor.api.core.json.GsonOptions;
import net.impactdev.impactor.api.text.ComponentProcessor;
import net.impactdev.impactor.translations.TranslationManager;
import net.impactdev.impactor.translations.TranslationRepository;
import net.impactdev.impactor.translations.ImpactorTranslationRepository;
import net.kyori.adventure.translation.Translator;
import org.jetbrains.annotations.NotNull;

import java.io.FileReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Supplier;
import java.util.stream.Stream;

public class ImpactorTranslationManager implements TranslationManager {

    private final TranslationRepository repository;
    private final ComponentProcessor processor;

    private final Locale defaultLocale;
    private final Path root;
    private final Map<Locale, Supplier<InputStream>> bundled;

    private final Cache<Locale, BoundTranslations> translations = Caffeine.newBuilder().build();
    private final Set<Locale> installed = ConcurrentHashMap.newKeySet();

    public ImpactorTranslationManager(ManagerBuilder builder) {
        this.repository = ((ImpactorTranslationRepository) builder.repository).manager(this);
        this.processor = builder.processor;

        this.defaultLocale = builder.defaultLocale;
        this.root = builder.root;
        this.bundled = builder.bundled;
    }

    @Override
    public TranslationRepository repository() {
        return this.repository;
    }

    @Override
    public void reload() throws Exception {
        this.translations.invalidateAll();
        this.installed.clear();

        this.loadFromFileSystem(this.root.resolve("custom"));
        this.loadFromFileSystem(this.root.resolve("repository"));

        for (Map.Entry<Locale, Supplier<InputStream>> entry : this.bundled.entrySet()) {
            var locale = entry.getKey();
            var supplier = entry.getValue();

            if (this.installed.add(entry.getKey())) {
                var content = GsonOptions.PRETTY.fromJson(new InputStreamReader(supplier.get()), JsonObject.class);
                this.translations.put(locale, BoundTranslations.fromJson(content));
            }
        }
    }

    @Override
    public Path directory() {
        return this.root;
    }

    @Override
    public Locale defaultLocale() {
        return this.defaultLocale;
    }

    @Override
    public Set<Locale> installed() {
        return ImmutableSet.copyOf(this.installed);
    }

    @Override
    public ComponentProcessor processor() {
        return this.processor;
    }

    public BoundTranslations fetch(Locale locale) {
        return this.translations.get(
                locale,
                key -> Optional.ofNullable(this.translations.getIfPresent(this.defaultLocale()))
                        .orElseThrow(() -> new IllegalStateException("Fallback locale had no registration..."))
        );
    }

    private void loadFromFileSystem(Path directory) {
        try (Stream<Path> stream = Files.list(directory)) {
            List<Path> translations = stream.filter(ImpactorTranslationManager::isConfigurationFile).toList();
            for (Path translation : translations) {
                try {
                    Map.Entry<Locale, BoundTranslations> result = this.loadTranslationsFromFile(translation);
                    if (this.installed.add(result.getKey())) {
                        this.translations.put(result.getKey(), result.getValue());
                    }
                } catch (Exception e) {
                    throw new RuntimeException("Error loading locale file: " + translation.getFileName(), e);
                }
            }
        } catch (Exception e) {
            throw new RuntimeException("Error loading locale files...", e);
        }

        this.translations.asMap().forEach((locale, config) -> {
            Locale noCountry = Locale.of(locale.getLanguage());
            if (!locale.equals(noCountry) && this.installed.add(noCountry)) {
                this.translations.put(locale, config);
            }
        });
    }

    private Map.Entry<Locale, BoundTranslations> loadTranslationsFromFile(Path target) throws Exception {
        String name = target.getFileName().toString();
        String localeString = name.substring(0, name.length() - ".conf".length());
        Locale locale = Translator.parseLocale(localeString);
        if (locale == null) {
            throw new IllegalStateException("Unknown locale '" + localeString + "' - skipping registration");
        }

        Gson gson = new GsonBuilder().setPrettyPrinting().create();
        JsonObject json = gson.fromJson(new FileReader(target.toFile()), JsonObject.class);

        return Maps.immutableEntry(locale, BoundTranslations.fromJson(json));
    }

    /**
     * Parses a locale in an attempt to display a more known display language.
     *
     * @param locale Locale to parse
     * @return The updated display language, as necessary
     * @see <a href="https://github.com/LuckPerms/LuckPerms/blob/master/common/src/main/java/me/lucko/luckperms/common/locale/TranslationManager.java#L222-L237">LuckPerms source</a>
     * @since 6.0.0
     */
    public static String localeDisplayName(Locale locale) {
        if (locale.getLanguage().equals("zh")) {
            if (locale.getCountry().equals("CN")) {
                return "简体中文"; // Chinese (Simplified)
            } else if (locale.getCountry().equals("TW")) {
                return "繁體中文"; // Chinese (Traditional)
            }
            return locale.getDisplayCountry(locale) + locale.getDisplayLanguage(locale);
        }

        if (locale.getLanguage().equals("en") && locale.getCountry().equals("PT")) {
            return "Pirate";
        }

        return locale.getDisplayLanguage(locale);
    }

    public static boolean isConfigurationFile(Path path) {
        return path.getFileName().toString().endsWith(".conf");
    }

    public static final class ManagerBuilder implements TranslationManager.Builder {

        private TranslationRepository repository;
        private ComponentProcessor processor;
        private Locale defaultLocale;
        private Path root;
        private final Map<Locale, Supplier<InputStream>> bundled = new HashMap<>();

        @Override
        public Builder repository(@NotNull TranslationRepository repository) {
            this.repository = repository;
            return this;
        }

        @Override
        public Builder processor(@NotNull ComponentProcessor processor) {
            this.processor = processor;
            return this;
        }

        @Override
        public Builder installed(@NotNull Path path) {
            this.root = path;
            return this;
        }

        @Override
        public Builder baseLocale(@NotNull Locale locale) {
            this.defaultLocale = locale;
            return this;
        }

        @Override
        public Builder bundled(Locale bundled, @NotNull Supplier<InputStream> supplier) {
            this.bundled.put(bundled, supplier);
            return this;
        }

        @Override
        public TranslationManager build() {
            return new ImpactorTranslationManager(this);
        }
    }
}
