package net.impactdev.impactor.modules.text.placeholders.processors;

import com.google.common.collect.Maps;
import net.impactdev.impactor.api.text.ComponentProcessor;
import net.impactdev.impactor.api.text.placeholders.PlaceholderArguments;
import net.impactdev.impactor.api.text.placeholders.PlaceholderService;
import net.kyori.adventure.key.Key;
import net.kyori.adventure.pointer.Pointered;
import net.kyori.adventure.pointer.Pointers;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.minimessage.MiniMessage;
import net.kyori.adventure.text.minimessage.tag.Tag;
import net.kyori.adventure.text.minimessage.tag.resolver.TagResolver;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.Map;
import java.util.StringJoiner;

public final class MiniMessageProcessor implements ComponentProcessor {

    private final MiniMessage miniMessage;

    public MiniMessageProcessor(MiniMessage delegate) {
        this.miniMessage = delegate;
    }

    @Override
    public Component parse(@NotNull String input, @Nullable Pointered relative, @NotNull Pointers context) {
        if (relative != null) {
            return this.miniMessage.deserialize(input, relative, this.resolvers(context));
        } else {
            return this.miniMessage.deserialize(input, this.resolvers(context));
        }
    }

    @SuppressWarnings("PatternValidation")
    private TagResolver[] resolvers(Pointers context) {
        var service = Impactor.registry().require(PlaceholderService.class);
        var placeholders = service.parsers();

        Map<String, TagResolver> resolvers = Maps.newHashMap();
        return placeholders.keySet().stream()
                .map(Key::namespace)
                .distinct()
                .map(namespace -> resolvers.computeIfAbsent(namespace, in -> TagResolver.resolver(in, (args, ctx) -> {
                    final var arg = args.popOr("Invalid placeholder key, no path specified");
                    final Key target = Key.key(namespace, arg.lowerValue());
                    final PlaceholderArguments arguments = PlaceholderArguments.create(args);

                    return service.parser(target)
                            .map(parser -> parser.parse(ctx.target(), arguments, context))
                            .filter(result -> !result.equals(Component.empty()))
                            .map(Tag::selfClosingInserting)
                            .orElseGet(() -> {
                                StringJoiner joiner = new StringJoiner(":");
                                joiner.add(target.asString());

                                while (arguments.hasNext()) {
                                    joiner.add(arguments.pop());
                                }

                                return Tag.selfClosingInserting(Component.text("<" + joiner + ">"));
                            });
                })))
                .toArray(TagResolver[]::new);
    }
}
