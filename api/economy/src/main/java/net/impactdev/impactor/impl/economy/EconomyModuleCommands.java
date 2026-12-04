package net.impactdev.impactor.impl.economy;

import org.incendo.cloud.annotations.Command;
import org.incendo.cloud.annotations.Permission;
import org.incendo.cloud.annotations.processing.CommandContainer;

@CommandContainer
public class EconomyModuleCommands {

    private EconomyServiceRegistry registry;

    EconomyModuleCommands(EconomyServiceRegistry registry) {
        this.registry = registry;
    }

    @Command("economy|eco services")
    @Permission("impactor.commands.economy.admin")
    public void services() {

    }

}
