package net.impactdev.impactor.fabric.commands;

import net.impactdev.impactor.api.commands.CommandSource;
import net.kyori.adventure.key.Key;
import net.kyori.adventure.pointer.Pointer;
import net.minecraft.commands.CommandSourceStack;
import org.checkerframework.checker.nullness.qual.NonNull;
import org.incendo.cloud.SenderMapper;

public final class FabricSenderMapper implements SenderMapper<CommandSourceStack, CommandSource> {

    @Override
    public @NonNull CommandSource map(@NonNull CommandSourceStack base) {
        return (CommandSource) base;
    }

    @Override
    public @NonNull CommandSourceStack reverse(@NonNull CommandSource mapped) {
        return ((CommandSourceBridge) mapped).bridge$asNative();
    }

}
