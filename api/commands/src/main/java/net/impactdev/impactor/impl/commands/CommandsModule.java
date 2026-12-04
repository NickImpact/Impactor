package net.impactdev.impactor.impl.commands;

import com.google.auto.service.AutoService;
import net.impactdev.impactor.bootstrap.ImpactorBootstrapper;
import net.impactdev.impactor.bootstrap.ImpactorModule;
import org.slf4j.LoggerFactory;

@AutoService(ImpactorModule.class)
public final class CommandsModule extends ImpactorModule {

    public CommandsModule(ImpactorBootstrapper bootstrapper) {
        super(bootstrapper, LoggerFactory.getLogger("impactor/commands"));
    }

    @Override
    public void initialize() {

    }
}
