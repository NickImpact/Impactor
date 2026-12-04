package net.impactdev.impactor.api.commands;

import org.incendo.cloud.CommandManager;
import org.incendo.cloud.SenderMapper;
import org.incendo.cloud.processors.confirmation.ConfirmationManager;
import org.incendo.cloud.processors.requirements.RequirementPostprocessor;

/**
 * Represents the processor responsible for establishing a {@link CommandManager}. This system is effectively
 * responsible for establishing how commands are performed. Internally, this should be based on
 * <a href="https://cloud.incendo.org/">cloud from the incendo group</a>.
 *
 * @param <Native> The native command source for a platform.
 * @since 6.0.0
 */
public interface CommandProcessor<Native> {

    /**
     * The command manager attached to this processor.
     *
     * @return The command manager
     * @since 6.0.0
     */
    CommandManager<CommandSource> manager();

    /**
     * Represents a {@link SenderMapper} that maps the given platform-specific sender to Impactor's
     * {@link CommandSource}.
     *
     * @return The mapper responsible for translating between platform and Impactor command sources
     * @since 6.0.0
     */
    SenderMapper<Native, CommandSource> sourceMapper();

    /**
     * The confirmation manager responsible for handling command confirmations for this processor.
     *
     * @return The confirmation manager
     * @since 6.0.0
     */
    ConfirmationManager<CommandSource> confirmations();

    /**
     * The postprocessor responsible for handling command requirements for this processor.
     *
     * @return The postprocessor responsible for handling command requirements
     * @since 6.0.0
     */
    RequirementPostprocessor<CommandSource, CommandRequirement> requirements();

}
