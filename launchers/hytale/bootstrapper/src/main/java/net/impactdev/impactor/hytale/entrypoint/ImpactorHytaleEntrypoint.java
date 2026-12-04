package net.impactdev.impactor.hytale.entrypoint;

import com.hypixel.hytale.server.core.plugin.JavaPlugin;
import com.hypixel.hytale.server.core.plugin.JavaPluginInit;
import com.hypixel.hytale.server.core.universe.Universe;
import net.impactdev.impactor.api.dependencies.bootstrapper.Bootstrapper;
import net.impactdev.impactor.api.dependencies.classloader.JarInJarClassLoader;
import org.jetbrains.annotations.NotNull;

public final class ImpactorHytaleEntrypoint extends JavaPlugin {

    private static final String JAR_NAME = "impactor-hytale.jarinjar";
    private static final String BOOTSTRAP_CLASS = "net.impactdev.impactor.hytale.ImpactorHytaleBootstrapper";

    private final Bootstrapper bootstrapper;

    public ImpactorHytaleEntrypoint(@NotNull JavaPluginInit init) {
        super(init);

        var loader = new JarInJarClassLoader(this.getClass().getClassLoader(), JAR_NAME);
        this.bootstrapper = loader.createBootstrapper(BOOTSTRAP_CLASS, JavaPlugin.class, this);
    }

    @Override
    protected void setup() {
        this.bootstrapper.construct();
    }

    @Override
    protected void start() {
        this.bootstrapper.start();
    }

    @Override
    protected void shutdown() {
        this.bootstrapper.shutdown();
    }
}
