package net.impactdev.impactor.api.commands.events;

import net.impactdev.impactor.api.commands.CommandSource;
import org.incendo.cloud.annotations.AnnotationParser;


public final class RegisterCommandsEvent {

    private final AnnotationParser<CommandSource> parser;

    public RegisterCommandsEvent(AnnotationParser<CommandSource> parser) {
        this.parser = parser;
    }

    public void register(Class<?>... containers) throws Exception {
        for (final Class<?> container : containers) {
            final Object instance = container.getConstructor().newInstance();
            this.parser.parse(instance);
        }
    }

    public void register(Object... containers) {
        this.parser.parse(containers);
    }

}
