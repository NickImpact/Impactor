package net.impactdev.impactor.hytale;

import com.hypixel.hytale.server.core.plugin.JavaPlugin;
import net.impactdev.impactor.bootstrap.ImpactorBootstrapper;
import net.impactdev.impactor.api.core.logging.SystemLogger;
import net.impactdev.impactor.api.core.logging.printing.ExceptionPrinter;
import net.impactdev.impactor.api.dependencies.bootstrapper.Bootstrapper;
import net.impactdev.impactor.api.dependencies.classpath.ClassPathAppender;
import net.impactdev.impactor.api.dependencies.classpath.JarInJarClasspathAppender;
import net.impactdev.impactor.api.platform.Platform;

import java.nio.file.Path;

public final class ImpactorHytaleBootstrapper implements ImpactorBootstrapper, Bootstrapper, Bootstrapper.Entrypoint<JavaPlugin> {

    private final JavaPlugin bootstrapper;
    private final SystemLogger logger;

    private final ImpactorHytalePlugin plugin;
    private final HytalePlatform platform;

    private final ClassPathAppender classPathAppender;

    public ImpactorHytaleBootstrapper(JavaPlugin bootstrapper) {
        this.bootstrapper = bootstrapper;
        this.logger = new HytaleSystemLogger(bootstrapper.getLogger());
        this.classPathAppender = new JarInJarClasspathAppender(this.getClass().getClassLoader());

        this.plugin = new ImpactorHytalePlugin(this);
        this.platform = new HytalePlatform();
    }

    @Override
    public void construct() {
        try {
            this.plugin.construct();
        } catch (Exception e) {
            ExceptionPrinter.print(e).log(this.logger);
        }
    }

    @Override
    public void start() {
        try {
            this.plugin.start();
        } catch (Exception e) {
            ExceptionPrinter.print(e).log(this.logger);
        }
    }

    @Override
    public void shutdown() {
        try {
            this.plugin.shutdown();
        } catch (Exception e) {
            ExceptionPrinter.print(e).log(this.logger);
        }
    }

    @Override
    public JavaPlugin entrypoint() {
        return this.bootstrapper;
    }

    @Override
    public SystemLogger logger() {
        return this.logger;
    }

    @Override
    public Platform platform() {
        return this.platform;
    }

    @Override
    public ClassPathAppender classpathAppender() {
        return this.classPathAppender;
    }

    @Override
    public Path dataDirectory() {
        return null;
    }

    @Override
    public Path configDirectory() {
        return null;
    }
}
