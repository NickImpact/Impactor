package net.impactdev.impactor.modules;

import net.impactdev.impactor.api.core.registry.builders.BuilderProvider;
import net.impactdev.impactor.api.core.registry.factories.FactoryProvider;
import net.impactdev.impactor.api.core.registry.services.ServiceProvider;
import net.impactdev.impactor.api.dependencies.Dependency;
import net.impactdev.impactor.bootstrap.ImpactorLauncher;

import java.util.Set;

/**
 * Represents a module within Impactor. Modules are expected to
 *
 * @since 6.0.0
 */
public interface ImpactorModule {

    /**
     *
     * @since 6.0.0
     */
    void construct(ImpactorLauncher launcher, Registries registries);

    /**
     * Responsible for initializing the module. During this phase, modules should register any events
     * necessary for the module to function. If further work is needed past initialization, consider
     * using the lifecycle events from the API package.
     *
     * @since 6.0.0
     */
    void initialize(ImpactorLauncher launcher);

    /**
     *
     */
    void shutdown();

    /**
     * Specifies a set of base dependencies required by the module for proper functionality.
     * Further dependencies may be requested as necessary as functionality demands. These dependencies
     * should simply be the base needs.
     *
     * @return A set of unique dependencies necessary for this module to function
     * @since 6.0.0
     */
    default Set<Dependency> dependencies() {
        return Set.of();
    }

    /**
     *
     *
     * @since 6.0.0
     */
    interface Registries {

        /**
         *
         * @return
         * @since 6.0.0
         */
        ServiceProvider.Mutable services();

        /**
         *
         * @return
         * @since 6.0.0
         */
        BuilderProvider.Mutable builders();

        /**
         *
         * @return
         * @since 6.0.0
         */
        FactoryProvider.Mutable factories();

    }

}
