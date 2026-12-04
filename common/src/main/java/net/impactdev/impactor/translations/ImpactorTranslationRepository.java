package net.impactdev.impactor.translations;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import net.impactdev.impactor.api.config.KeyedConfiguration;
import net.impactdev.impactor.api.config.adapter.ConfigurationAdapters;
import net.impactdev.impactor.api.core.json.GsonOptions;
import net.impactdev.impactor.api.schedulers.utility.Futures;
import net.impactdev.impactor.modules.text.translations.ImpactorTranslationManager;
import net.kyori.adventure.audience.Audience;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import org.checkerframework.checker.nullness.qual.MonotonicNonNull;
import org.jetbrains.annotations.NotNull;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CompletableFuture;
import java.util.function.Predicate;
import java.util.stream.Stream;

public final class ImpactorTranslationRepository implements TranslationRepository {

    private static final String USER_AGENT = "Impactor";
    private static final String INFO_URL = "https://metadata.impactdev.net/impactor/translations";
    private static final String DOWNLOAD_URL = "https://metadata.impactdev.net/impactor/translations/%s";

    private final long maxCacheAge;
    private final long maxBundleSize;

    private @MonotonicNonNull TranslationManager manager;

    public ImpactorTranslationRepository() {
        KeyedConfiguration config = KeyedConfiguration.builder()
                .keys(TranslationConfigKeys.class)
                .adapter(ConfigurationAdapters.hocon(
                        Paths.get("config", "impactor", "translations.conf"),
                        () -> ResourceFetcher.resource(root -> root.resolve("translations").resolve("translations.conf"))
                ))
                .build();

        this.maxCacheAge = config.get(TranslationConfigKeys.MAX_CACHE_AGE);
        this.maxBundleSize = config.get(TranslationConfigKeys.MAX_BUNDLE_SIZE);
    }

    public ImpactorTranslationRepository manager(TranslationManager manager) {
        this.manager = manager;
        return this;
    }

    @Override
    public CompletableFuture<Set<LanguageDetails>> available() {
        return Futures.execute(() -> this.fetch().languages());
    }

    @Override
    public CompletableFuture<Boolean> refresh(Audience audience) {
        return Futures.execute(() -> {
            long last = this.readRepoStatus();
            long since = System.currentTimeMillis() - last;

            if (since <= this.maxCacheAge) {
                return false;
            }

            var metadata = this.fetch();
            if (since <= metadata.age()) {
                return false;
            }

            this.downloadAndInstall(metadata.languages(), audience).join();
            return true;
        });
    }

    @Override
    public CompletableFuture<Void> downloadAndInstall(@NotNull Set<LanguageDetails> languages, @NotNull Audience audience) {
        return Futures.execute(() -> {
            Path target = this.manager.directory().resolve("repository");
            this.clear(target, ImpactorTranslationManager::isConfigurationFile);
            Files.createDirectories(target);

            for (LanguageDetails language : languages) {
                Request request = new Request.Builder()
                        .header("User-Agent", USER_AGENT)
                        .url(String.format(DOWNLOAD_URL, language.id()))
                        .build();

                try (TranslationClient client = new TranslationClient()) {
                    try (Response response = client.request(request)) {
                        try (ResponseBody body = response.body()) {
                            if (body == null) {
                                throw new RuntimeException("No payload in response");
                            }

                            Path content = target.resolve(language.id() + ".conf");
                            try (InputStream stream = new LimitedInputStream(body.byteStream(), this.maxBundleSize)) {
                                Files.copy(stream, content, StandardCopyOption.REPLACE_EXISTING);
                            }
                        }
                    }
                }
            }

            this.writeLastRefreshAttempt();
            this.manager.reload();
        });
    }

    private void writeLastRefreshAttempt() {
        Path status = this.manager.directory().resolve("repository").resolve("status.json");
        try (BufferedWriter writer = Files.newBufferedWriter(status, StandardCharsets.UTF_8)) {
            JsonObject payload = new JsonObject();
            payload.add("refresh", new JsonPrimitive(System.currentTimeMillis()));
            GsonOptions.PRETTY.toJson(payload, writer);
        } catch (Exception e) {
            throw new RuntimeException("Failed to write updated status", e);
        }
    }

    private long readRepoStatus() {
        Path status = this.manager.directory().resolve("repository").resolve("status.json");

        if (Files.exists(status)) {
            try (BufferedReader reader = Files.newBufferedReader(status, StandardCharsets.UTF_8)) {
                JsonObject payload = GsonOptions.PRETTY.fromJson(reader, JsonObject.class);
                if (payload.has("refresh")) {
                    return payload.get("refresh").getAsLong();
                }
            } catch (Exception e) {
                throw new RuntimeException("Failed to read status", e);
            }
        }

        return 0L;
    }

    private void clear(Path directory, Predicate<Path> filter) {
        try (Stream<Path> paths = Files.list(directory).filter(filter)) {
            paths.forEach(path -> {
                try {
                    Files.delete(path);
                } catch (Exception ignored) {}
            });
        } catch (Exception ignored) {}
    }

    private MetadataResponse fetch() throws Exception {
        Request request = new Request.Builder()
                .header("User-Agent", USER_AGENT)
                .url(INFO_URL)
                .build();

        JsonObject payload;
        try (TranslationClient client = new TranslationClient()) {
            try (Response response = client.request(request)) {
                try (ResponseBody body = response.body()) {
                    if (body == null) {
                        throw new RuntimeException("No payload in response");
                    }

                    try (InputStream stream = new LimitedInputStream(body.byteStream(), this.maxBundleSize)) {
                        try (BufferedReader reader = new BufferedReader(new InputStreamReader(stream, StandardCharsets.UTF_8))) {
                            payload = GsonOptions.DEFAULT.fromJson(reader, JsonObject.class);
                        }
                    }
                }
            }
        }

        Set<LanguageDetails> available = new LinkedHashSet<>();
        for (Map.Entry<String, JsonElement> language : payload.get("languages").getAsJsonObject().entrySet()) {
            available.add(LanguageDetails.decode(language.getKey(), language.getValue().getAsJsonObject()));
        }

        available.removeIf(details -> details.progress() <= 0);

        long age = payload.get("age").getAsLong();
        return new MetadataResponse(age, available);
    }
}
