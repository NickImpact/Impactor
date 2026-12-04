package net.impactdev.impactor.fabric.commands;

import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.impactdev.impactor.api.commands.CommandProcessor;
import net.impactdev.impactor.api.commands.CommandSource;
import net.minecraft.commands.CommandSourceStack;
import org.apache.logging.log4j.Logger;
import org.incendo.cloud.CommandManager;
import org.incendo.cloud.SenderMapper;
import org.incendo.cloud.execution.ExecutionCoordinator;
import org.incendo.cloud.fabric.FabricServerCommandManager;

public class FabricCommandProcessor extends CommandProcessor<CommandSourceStack> {

    protected FabricCommandProcessor(Logger logger) {
        super(logger);
        CommandRegistrationCallback.EVENT.register(((dispatcher, accessor, environment) -> {
            try {
                this.initialize();
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        }));
    }

    @Override
    protected CommandManager<CommandSource> manager() {
        return new FabricServerCommandManager<>(
                ExecutionCoordinator.asyncCoordinator(),
                this.mapper()
        );
    }

    @Override
    protected SenderMapper<CommandSourceStack, CommandSource> mapper() {
        return new FabricSenderMapper();
    }

}
