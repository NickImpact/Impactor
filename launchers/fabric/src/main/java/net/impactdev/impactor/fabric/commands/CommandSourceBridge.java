package net.impactdev.impactor.fabric.commands;

import net.minecraft.commands.CommandSourceStack;

public interface CommandSourceBridge {

    CommandSourceStack bridge$asNative();

}
