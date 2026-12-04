package net.impactdev.impactor.bootstrap;

import org.slf4j.Logger;

/**
 * @since 6.0.0
 */
public abstract class ImpactorModule {

    protected final ImpactorBootstrapper bootstrapper;
    protected final Logger logger;

    protected ImpactorModule(final ImpactorBootstrapper bootstrapper, final Logger logger) {
        this.bootstrapper = bootstrapper;
        this.logger = logger;
    }

    /**
     * Responsible for setting up the API module. This initialization occurs during the construction phase,
     * and modules which need delayed registration should do so by registering onto the respective lifecycle
     * phases.
     *
     * @since 6.0.0
     */
    public abstract void initialize();
}
