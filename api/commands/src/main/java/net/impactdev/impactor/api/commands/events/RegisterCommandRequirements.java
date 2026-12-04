package net.impactdev.impactor.api.commands.events;

import io.leangen.geantyref.TypeToken;
import net.impactdev.impactor.api.commands.CommandRequirement;
import net.impactdev.impactor.api.commands.CommandSource;
import org.incendo.cloud.annotations.AnnotationParser;
import org.incendo.cloud.key.CloudKey;
import org.incendo.cloud.processors.requirements.Requirements;
import org.incendo.cloud.processors.requirements.annotation.RequirementBindings;
import org.jetbrains.annotations.NotNull;

import java.lang.annotation.Annotation;
import java.util.function.Function;

/**
 * Responsible for registering command requirements.
 *
 * @since 6.0.0
 */
public final class RegisterCommandRequirements {

    /**
     * The key used for requirements configured through Impactor.
     *
     * @since 6.0.0
     */
    public static final CloudKey<Requirements<CommandSource, CommandRequirement>> KEY = CloudKey.of(
            "impactor:requirements",
            new TypeToken<>() {}
    );

    private final RequirementBindings<CommandSource, CommandRequirement> bindings;

    public RegisterCommandRequirements(AnnotationParser<CommandSource> parser) {
        this.bindings = RequirementBindings.create(parser, KEY);
    }

    /**
     * Registers a new command requirement bound to the given annotation, binding it to the annotation processor.
     * With this registration, command containers annotated with the given annotation will have the given requirement
     * applied to them when it comes to permitting command execution.
     *
     * <p>Note: This ONLY applies to commands registered through the annotation processor. If using the command
     * builder, you can ignore this call for registration and instead declare your requirements at the time of
     * command registration.</p>
     *
     * @param annotation The annotation to bind to the requirement
     * @param requirement The actual requirement handler
     * @param <A> The type of the annotation to bind to the requirement
     * @since 6.0.0
     * @see <a href="https://cloud.incendo.org/processors/requirements/#builders">Requirement Registration Options</a>
     */
    public <A extends Annotation> void register(final @NotNull Class<A> annotation, final @NotNull Function<A, CommandRequirement> requirement){
        this.bindings.register(annotation, requirement);
    }

}
