package net.impactdev.impactor.hytale;

import com.hypixel.hytale.server.core.Message;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.TextComponent;
import net.kyori.adventure.text.format.Style;
import net.kyori.adventure.text.format.TextColor;
import net.kyori.adventure.text.format.TextDecoration;
import org.checkerframework.checker.nullness.qual.NonNull;
import org.jetbrains.annotations.NotNull;

import java.awt.*;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class HytaleComponentTranslator {

    // Conservative URL matcher (protocol required)
    private static final Pattern URL_PATTERN = Pattern.compile(
            "(https?://[\\w\\-._~:/?#\\[\\]@!$&'()*+,;=%]+)",
            Pattern.CASE_INSENSITIVE
    );

    @NotNull
    public static Message adapt(final @NotNull Component component) {
        Message message = Message.empty();

        for (StyledSegment segment : parse(component)) {
            Message part = Message.raw(segment.text);

            if (segment.isLink) {
                part.link(segment.linkTarget);

                // Optional but recommended: color hint for links
                if (segment.color != null) {
                    part.color(segment.color);
                } else {
                    part.color(Color.CYAN);
                }
            } else if (segment.color != null) {
                part.color(segment.color);
            }

            part.bold(segment.bold);
            part.italic(segment.italic);
            part.monospace(segment.monospace);

            message = Message.join(message, part);
        }

        return message;
    }

    public static Message adaptPlain(Component component) {
        return Message.raw(component instanceof TextComponent tc
                ? tc.content()
                : component.toString()
        );
    }

    public record StyledSegment(
            String text,
            Color color,          // Hex color or null
            boolean bold,
            boolean italic,
            boolean monospace,
            boolean isLink,
            String linkTarget
    ) { }

    public static @NonNull List<StyledSegment> parse(Component component) {
        List<StyledSegment> segments = new ArrayList<>();
        flattenComponent(component, Style.empty(), segments);
        return segments;
    }

    private static void flattenComponent(
            @NonNull Component component,
            @NonNull Style inheritedStyle,
            @NonNull List<StyledSegment> segments
    ) {
        Style mergedStyle = inheritedStyle.merge(component.style());

        if (component instanceof TextComponent textComponent) {
            String content = textComponent.content();
            if (!content.isEmpty()) {
                splitTextForUrls(content, mergedStyle, segments);
            }
        }

        for (Component child : component.children()) {
            flattenComponent(child, mergedStyle, segments);
        }
    }

    private static void splitTextForUrls(
            String text,
            Style style,
            List<StyledSegment> segments
    ) {
        Matcher matcher = URL_PATTERN.matcher(text);
        int last = 0;

        while (matcher.find()) {
            if (matcher.start() > last) {
                segments.add(createSegment(
                        text.substring(last, matcher.start()),
                        style,
                        false,
                        null
                ));
            }

            String url = matcher.group(1);
            segments.add(createSegment(
                    url,
                    style,
                    true,
                    url
            ));

            last = matcher.end();
        }

        if (last < text.length()) {
            segments.add(createSegment(
                    text.substring(last),
                    style,
                    false,
                    null
            ));
        }
    }

    private static StyledSegment createSegment(
            String text,
            Style style,
            boolean isLink,
            String linkTarget
    ) {
        TextColor color = style.color();

        return new StyledSegment(
                text,
                color != null ? Color.decode(color.asHexString()) : null,
                style.decoration(TextDecoration.BOLD) == TextDecoration.State.TRUE,
                style.decoration(TextDecoration.ITALIC) == TextDecoration.State.TRUE,
                style.decoration(TextDecoration.UNDERLINED) == TextDecoration.State.TRUE,
                isLink,
                linkTarget
        );
    }

}
