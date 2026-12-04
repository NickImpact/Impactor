package net.impactdev.impactor.fabric.mixin.minecraft.commands;

import net.impactdev.impactor.fabric.commands.CommandSourceBridge;
import net.minecraft.commands.CommandSourceStack;
import org.spongepowered.asm.mixin.Mixin;

@Mixin(CommandSourceStack.class)
public abstract class FabricCommandSourceStackMixin implements CommandSourceBridge {

    @Override
    public CommandSourceStack bridge$asNative() {
        return (CommandSourceStack) (Object) this;
    }
}
