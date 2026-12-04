package net.impactdev.impactor.api.config.adapter;

import org.jetbrains.annotations.Nullable;

import java.io.InputStream;
import java.nio.file.Path;
import java.util.function.Supplier;

public final class ConfigurationAdapters {

    /**
     *
     * @param path
     * @return
     * @since 6.0.0
     */
    public static ConfigurationAdapter hocon(Path path) {
        return Impactor.registry().require(Factory.class).hocon(path, null);
    }

    /**
     *
     * @param path
     * @param supplier
     * @return
     * @since 6.0.0
     */
    public static ConfigurationAdapter hocon(Path path, Supplier<InputStream> supplier) {
        return Impactor.registry().require(Factory.class).hocon(path, supplier);
    }

    /**
     *
     * @param path
     * @return
     * @since 6.0.0
     */
    public static ConfigurationAdapter yaml(Path path) {
        return Impactor.registry().require(Factory.class).yaml(path, null);
    }

    /**
     *
     * @param path
     * @param supplier
     * @return
     * @since 6.0.0
     */
    public static ConfigurationAdapter yaml(Path path, Supplier<InputStream> supplier) {
        return Impactor.registry().require(Factory.class).yaml(path, supplier);
    }

    /**
     *
     * @param path
     * @return
     * @since 6.0.0
     */
    public static ConfigurationAdapter json(Path path) {
        return Impactor.registry().require(Factory.class).json(path, null);
    }

    /**
     *
     * @param path
     * @param supplier
     * @return
     * @since 6.0.0
     */
    public static ConfigurationAdapter json(Path path, Supplier<InputStream> supplier) {
        return Impactor.registry().require(Factory.class).json(path, supplier);
    }

    public interface Factory {

        /**
         *
         * @param path
         * @param supplier
         * @return
         * @since 6.0.0
         */
        ConfigurationAdapter hocon(Path path, @Nullable Supplier<InputStream> supplier);

        /**
         *
         * @param path
         * @param supplier
         * @return
         * @since 6.0.0
         */
        ConfigurationAdapter yaml(Path path, @Nullable Supplier<InputStream> supplier);

        /**
         *
         * @param path
         * @param supplier
         * @return
         * @since 6.0.0
         */
        ConfigurationAdapter json(Path path, @Nullable Supplier<InputStream> supplier);

        /**
         *
         * @param prefix
         * @return
         * @since 6.0.0
         */
        ConfigurationAdapter environment(String prefix);

        /**
         *
         * @param prefix
         * @return
         * @since 6.0.0
         */
        ConfigurationAdapter systemProperties(String prefix);

    }

}
