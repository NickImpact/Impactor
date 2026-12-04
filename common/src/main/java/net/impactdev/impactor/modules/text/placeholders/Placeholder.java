package net.impactdev.impactor.modules.text.placeholders;

import net.impactdev.impactor.api.text.placeholders.PlaceholderParser;
import net.kyori.adventure.key.Key;

public record Placeholder(Key key, PlaceholderParser parser) { }
