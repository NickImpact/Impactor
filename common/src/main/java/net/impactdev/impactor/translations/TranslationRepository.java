package net.impactdev.impactor.translations;

import net.kyori.adventure.audience.Audience;
import org.jetbrains.annotations.NotNull;

import java.util.Set;
import java.util.concurrent.CompletableFuture;

public interface TranslationRepository {

    /**
     * Fetches a set of currently available languages that apply to the hosting
     * translation manager. This will make a web-based request to a particular endpoint
     * to fulfill the given request.
     *
     * @return A future which contains the set of languages available to the translation
     * manager.
     */
    CompletableFuture<Set<LanguageDetails>> available();

    /**
     * Attempts to refresh the current translation set such that given rules apply.
     * If any rule fails validation, the refresh attempt will be marked invalid and
     * no action will occur.
     *
     * @param audience The audience to forward updates to
     * @return A future which will process the refresh request and indicate whether
     * a refresh successfully occurred.
     */
    CompletableFuture<Boolean> refresh(Audience audience);

    /**
     * Downloads the latest translations from the target download endpoint. Information about the
     * download will be forwarded to an empty audience when running this method, so details
     * about the transaction will not be forwarded to an end user. This rule is however broken
     * in the event a failure occurs for a particular language, in which an exception will be
     * sent to the server.
     *
     * @param languages The set of languages to download and install
     * @return A future responsible for enacting the transaction
     */
    default CompletableFuture<Void> downloadAndInstall(final @NotNull Set<LanguageDetails> languages) {
        return this.downloadAndInstall(languages, Audience.empty());
    }

    /**
     * Downloads the latest translations from the target download endpoint. Information about the
     * download will be forwarded to the target audience in regard to progress made by the download
     * process. Once complete, the translation manager hosting this particular repository will
     * be forcibly reloaded to adhere to the new translation set.
     *
     * @param languages The set of languages to download and install
     * @param audience The audience information should be forwarded to
     * @return A future responsible for enacting the transaction
     */
    CompletableFuture<Void> downloadAndInstall(final @NotNull Set<LanguageDetails> languages, final @NotNull Audience audience);

}
