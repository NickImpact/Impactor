package net.impactdev.impactor.bootstrap;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.InputStream;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Optional;
import java.util.ServiceLoader;
import java.util.function.Function;

public abstract class ImpactorBootstrapper {

    protected final Logger logger = LoggerFactory.getLogger("impactor/bootstrap");

    /**
     * Represents the location where data specific to Impactor should be stored.
     *
     * @return
     * @since 6.0.0
     */
    public abstract Path dataDirectory();

    /**
     * Represents the location where configuration files for Impactor should be stored.
     *
     * @return
     * @since 6.0.0
     */
    public abstract Path configDirectory();

    /**
     * Bootstraps the individual modules for Impactor's APIs. This is responsible for discovery of the
     * individual modules, and injecting necessary components for proper initialization.
     *
     * @since 6.0.0
     */
    public void bootstrap() {
        final ServiceLoader<ImpactorModule> modules = ServiceLoader.load(ImpactorModule.class);
        this.logger.debug("Found {} modules, initializing now...", modules.stream().count());

        for (ImpactorModule module : modules) {
            module.initialize();
        }
    }

    /**
     * Attempts to provide an {@link InputStream} for a given resource at the resolved path. Should this
     * resource fail to be found, an {@link IllegalStateException} will be thrown to indicate the failure.
     *
     * @param path A path created relative to the root path
     * @return The InputStream relative to the target file
     * @since 6.0.0
     */
    public InputStream resource(Function<Path, Path> path) {
        var target = path.apply(Paths.get("impactor"));
        return Optional.ofNullable(target.getClass().getClassLoader().getResourceAsStream(target.toString().replace("\\", "/")))
                .orElseThrow(() -> new IllegalStateException("Unable to locate resource: " + target));
    }

}
