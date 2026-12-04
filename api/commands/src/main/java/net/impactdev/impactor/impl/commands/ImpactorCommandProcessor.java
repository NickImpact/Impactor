package net.impactdev.impactor.impl.commands;

import com.github.benmanes.caffeine.cache.Caffeine;
import com.google.common.base.Strings;
import net.impactdev.impactor.api.commands.CommandProcessor;import net.impactdev.impactor.api.commands.CommandRequirement;
import net.impactdev.impactor.api.commands.CommandSource;
import net.impactdev.impactor.api.commands.events.CommandEvents;
import net.impactdev.impactor.api.commands.events.RegisterCommandRequirements;
import net.impactdev.impactor.api.commands.events.RegisterCommandsEvent;
import net.impactdev.impactor.bootstrap.PrettyPrinter;
import net.kyori.adventure.identity.Identity;
import net.kyori.adventure.pointer.Pointers;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.event.ClickEvent;
import net.kyori.adventure.text.event.HoverEvent;
import net.kyori.adventure.text.format.NamedTextColor;
import org.incendo.cloud.CommandManager;
import org.incendo.cloud.annotations.AnnotationParser;
import org.incendo.cloud.context.CommandInput;
import org.incendo.cloud.exception.CommandExecutionException;
import org.incendo.cloud.exception.handling.ExceptionContext;
import org.incendo.cloud.processors.cache.CaffeineCache;
import org.incendo.cloud.processors.confirmation.ConfirmationManager;
import org.incendo.cloud.processors.confirmation.annotation.ConfirmationBuilderModifier;
import org.incendo.cloud.processors.cooldown.CooldownManager;
import org.incendo.cloud.processors.cooldown.CooldownRepository;
import org.incendo.cloud.processors.cooldown.annotation.CooldownBuilderModifier;
import org.incendo.cloud.processors.requirements.RequirementPostprocessor;
import org.slf4j.Logger;

import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.concurrent.TimeUnit;

/**
 * Represents the processor responsible for establishing a {@link CommandManager}. This system is effectively
 * responsible for establishing how commands are performed. Internally, this should be based on
 * <a href="https://cloud.incendo.org/">cloud from the incendo group</a>.
 *
 * @since 6.0.0
 */
public abstract class ImpactorCommandProcessor<P> implements CommandProcessor<P> {

    private final Logger logger;

    private final ConfirmationManager<CommandSource> confirmations;
    private final CooldownManager<CommandSource> cooldowns;
    private final RequirementPostprocessor<CommandSource, CommandRequirement> requirements;

    private final AnnotationParser<CommandSource> parser;

    protected ImpactorCommandProcessor(Logger logger) {
        this.logger = logger;

        this.confirmations = ConfirmationManager.confirmationManager(builder ->
                builder.cache(CaffeineCache.of(Caffeine.newBuilder().expireAfterWrite(1, TimeUnit.MINUTES).build()))
                        .noPendingCommandNotifier(source -> Translations.COMMANDS_CONFIRMATION_NONE.send(source, Pointers.empty()))
                        .confirmationRequiredNotifier((source, context) ->
                                Translations.COMMANDS_CONFIRMATION_REQUIRED.send(source, Pointers.empty())
                        )
        );

        this.cooldowns = CooldownManager.cooldownManager(builder -> builder
                .repository(CooldownRepository.forCache(CaffeineCache.of(Caffeine.newBuilder().build())))
                .addActiveCooldownListener((source, command, cooldown, duration) -> {
                    source.sendMessage(
                            Component.translatable("impactor.commands.cooldown-active",
                            Component.text(duration.getSeconds())
                    ));
                })
        );

        this.requirements = RequirementPostprocessor.of(RegisterCommandRequirements.KEY, (context, requirement) -> {
            context.sender().sendMessage(requirement.invalid());
        });

        CommandManager<CommandSource> manager = this.manager();
        manager.registerCommandPostProcessor(this.confirmations.createPostprocessor());
        manager.registerCommandPostProcessor(this.cooldowns.createPostprocessor());
        manager.registerCommandPostProcessor(this.requirements());

        this.parser = new AnnotationParser<>(manager, CommandSource.class);
        ConfirmationBuilderModifier.install(this.parser);
        CooldownBuilderModifier.install(this.parser);

        manager.command(manager.commandBuilder("impactor")
                .literal("confirm")
                .handler(confirmations.createExecutionHandler())
        );

        manager.exceptionController().registerHandler(CommandExecutionException.class, ctx -> {
            var source = ctx.context().sender();
            var exception = ctx.exception();

            var message = Component.translatable("impactor.commands.exception.base").color(NamedTextColor.RED);
            var style = message.style();

            final StringWriter writer = new StringWriter();
            exception.printStackTrace(new PrintWriter(writer));

            final String trace = writer.toString().replace("\t", Strings.repeat(" ", 4));
            final var hover = Component.translatable("impactor.commands.exception.hover").color(NamedTextColor.YELLOW);

            style = style.hoverEvent(HoverEvent.hoverEvent(HoverEvent.Action.SHOW_TEXT, hover))
                    .clickEvent(ClickEvent.copyToClipboard(trace));

            source.sendMessage(message.style(style));
            this.printExecutionException(ctx);
        });
    }

    private void initialize() throws Exception {
        CommandEvents.REGISTER_REQUIREMENTS.publish(new RegisterCommandRequirements(this.parser));
        CommandEvents.REGISTER_COMMANDS.publish(new RegisterCommandsEvent(this.parser));
    }

    public AnnotationParser<CommandSource> parser() {
        return this.parser;
    }

    public final ConfirmationManager<CommandSource> confirmations() {
        return this.confirmations;
    }

    public final CooldownManager<CommandSource> cooldowns() {
        return this.cooldowns;
    }

    public final RequirementPostprocessor<CommandSource, CommandRequirement> requirements() {
        return this.requirements;
    }

    private void printExecutionException(ExceptionContext<CommandSource, CommandExecutionException> ctx) {
        final var exception = ctx.exception();
        final var source = ctx.context().sender();

        final CommandInput input = ctx.context().rawInput();
        final int cursor = ctx.context().rawInput().cursor();

        final var printer = new PrettyPrinter();
        printer.title("Command Execution Exception");
        printer.add("An error was encountered while processing a command. The following details")
                .add("may be useful in debugging the problem...")
                .newline()
                .add(input)
                .add(Strings.repeat(" ", cursor - 1) + "^")
                .newline()
                .kv("Source", source.get(Identity.DISPLAY_NAME));
        printer.hr('-')
                .title("Exception Details")
                .add(exception);

        printer.log(this.logger);
    }

}
