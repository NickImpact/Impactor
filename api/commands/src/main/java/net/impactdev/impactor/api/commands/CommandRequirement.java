package net.impactdev.impactor.api.commands;

import net.kyori.adventure.text.Component;
import org.incendo.cloud.processors.requirements.Requirement;

/**
 *
 * @since 6.0.0
 */
public interface CommandRequirement extends Requirement<CommandSource, CommandRequirement> {

    /**
     * The message to display when the requirement is invalid.
     *
     * @return The invalid message
     * @since 6.0.0
     */
    Component invalid();

}
