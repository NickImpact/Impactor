package net.impactdev.impactor.modded.mixin.minecraft.commands;

import net.impactdev.impactor.api.commands.CommandSource;
import net.kyori.adventure.platform.modcommon.AdventureCommandSourceStack;
import net.minecraft.commands.CommandSourceStack;
import org.spongepowered.asm.mixin.Mixin;

/**
 * Binds {@link CommandSourceStack} to {@link CommandSource}. This pairs with the adventure modded platform
 * to provide the common methods across the interfaces. While implementation of this mixin seems missing,
 * the adventure platform's mixin provides all the necessary implementation.
 *
 * @since 6.0.0
 * @see AdventureCommandSourceStack
 * @see net.kyori.adventure.platform.modcommon.impl.mixin.minecraft.commands.CommandSourceStackMixin
 */
@Mixin(CommandSourceStack.class)
public abstract class CommandSourceStackMixin implements CommandSource {
}
