package net.impactdev.impactor.test.bootstrap;

import net.impactdev.impactor.bootstrap.ImpactorBootstrapper;

import java.nio.file.Path;

public final class JUnitBootstrapper extends ImpactorBootstrapper {
    @Override
    public Path dataDirectory() {
        return null;
    }

    @Override
    public Path configDirectory() {
        return null;
    }

}
