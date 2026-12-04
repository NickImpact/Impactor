package net.impactdev.impactor.translations;

import com.google.errorprone.annotations.CanIgnoreReturnValue;
import net.impactdev.impactor.api.text.ComponentProcessor;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;

import java.io.InputStream;
import java.nio.file.Path;
import java.util.Locale;
import java.util.Set;
import java.util.function.Supplier;

/**
 * @since 6.0.0
 */
public interface TranslationManager {

    /**
     * Begins construction of a translation manager that will use translations from bundled assets
     *
     * @return The new bundled builder
     * @since 6.0.0
     */
    static Builder.Bundled bundled() {
        return Impactor.registry().require(Builder.Bundled.class);
    }

    /**
     * Begins construction of a remote-capable translation manager, where translations are to be loaded
     * from a remote source and then cached locally.
     *
     * @return The new remote builder
     * @since 6.0.0
     */
    static Builder.Remote remote() {
        return Impactor.registry().require(Builder.Remote.class);
    }

    /**
     * The component processor used to translate raw text into components.
     *
     * @return The component processor
     * @since 6.0.0
     */
    ComponentProcessor processor();

    /**
     * Reloads the translation manager, applying changes made to any custom translations since
     * the last update.
     *
     * @since 6.0.0
     */
    void reload() throws Exception;

    /**
     * Specifies the path where cached translations will be stored. This is the root directory
     * for any translations which are installed by the manager, as well as where custom
     * translations may exist.
     *
     * @return The path to installed translations
     * @since 6.0.0
     */
    Path directory();

    /**
     * Specifies the default locale for this translation manager.
     *
     * @return The default locale
     * @since 6.0.0
     */
    Locale locale();

    /**
     * Specifies the locales available for translation in this manager.
     *
     * @return The locales available
     * @since 6.0.0
     */
    Set<Locale> available();

    /**
     * Represents a translation manager capable of installing translations from bundled assets within the jar.
     *
     * @since 6.0.0
     */
    interface Bundled extends TranslationManager {

        /**
         * Indicates the root path for languages bundled within the jar.
         *
         * @return The path to bundled translations
         * @since 6.0.0
         */
        Path source();

    }

    /**
     * Represents a translation manager capable of installing translations from a remote source.
     *
     * @since 6.0.0
     */
    interface Remote extends TranslationManager {

        /**
         * Gets the translation repository used by this manager.
         *
         * @return The translation repository
         * @since 6.0.0
         */
        TranslationRepository repository();

    }

    /**
     * @since 6.0.0
     */
    interface Builder<T extends TranslationManager> {

        /**
         * Sets the default locale for this translation manager.
         *
         * @param locale The default locale
         * @return This builder
         * @since 6.0.0
         */
        Builder<T> locale(final @NotNull Locale locale);

        /**
         * Sets the component processor to use for this translation manager.
         *
         * @param processor The component processor to use
         * @return This builder
         * @since 6.0.0
         */
        Builder<T> processor(final @NotNull ComponentProcessor processor);

        /**
         * Builds the translation manager.
         *
         * @return The built translation manager
         * @since 6.0.0
         */
        T build();

        /**
         * Creates a translation manager that will install translations from bundled assets within the jar.
         *
         * @since 6.0.0
         */
        interface Bundled extends Builder<TranslationManager.Bundled> {

            /**
             * The root path directory for bundled translations within the JAR file.
             *
             * @param path The path to bundled translations
             * @return This builder
             * @since 6.0.0
             */
            Bundled source(final @NotNull Path path);

        }

        /**
         * Creates a translation manager that will install translations from a remote source, rather than
         * using bundled assets within the jar.
         *
         * @since 6.0.0
         */
        interface Remote extends Builder<TranslationManager.Remote> {

            /**
             * Sets the translation repository to use for this manager.
             *
             * @param repository The repository hosting translations for this manager
             * @return This builder
             * @since 6.0.0
             */
            @Contract("_ -> this")
            @CanIgnoreReturnValue
            Remote repository(final @NotNull TranslationRepository repository);

            /**
             * Refers to the path where installed translations will exist.
             *
             * @param path The path to installed translations
             * @return This builder
             * @since 6.0.0
             */
            @Contract("_ -> this")
            @CanIgnoreReturnValue
            Remote providedDirectory(final @NotNull Path path);

            /**
             * Registers a bundled translation pre-installed with the manager. As custom translations may
             * override these bundled translations, the input stream for the translation content is supplied
             * only if no content is registered.
             *
             * @param supplier The supplier for the bundled translations
             * @return This builder
             * @since 6.0.0
             */
            @Contract("_, _ -> this")
            @CanIgnoreReturnValue
            Remote supply(final Locale bundled, final @NotNull Supplier<InputStream> supplier);

        }

    }

}
