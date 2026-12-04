package net.impactdev.impactor.modules.text.placeholders;

import com.google.common.collect.ImmutableMap;
import net.impactdev.impactor.api.text.placeholders.PlaceholderParser;
import net.impactdev.impactor.api.text.placeholders.PlaceholderService;
import net.impactdev.impactor.api.text.placeholders.modifiers.ComponentModifier;
import net.kyori.adventure.key.Key;
import org.jetbrains.annotations.NotNull;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;


public final class ImpactorPlaceholderService implements PlaceholderService.Mutable {

    private final Map<Key, PlaceholderParser> parsers = new HashMap<>();
    private final Map<Character, ComponentModifier> modifiers = new HashMap<>();

    @Override
    public void initialize() {

    }

    @Override
    public void shutdown() {

    }

    @Override
    public void registerParser(@NotNull Key key, @NotNull PlaceholderParser parser) {
        this.parsers.put(key, parser);
    }

    @Override
    public void registerModifier(char identifier, @NotNull ComponentModifier modifier) {
        this.modifiers.put(identifier, modifier);
    }

    @Override
    public Optional<PlaceholderParser> parser(@NotNull Key key) {
        return Optional.ofNullable(this.parsers.get(key));
    }

    @Override
    public Map<Key, PlaceholderParser> parsers() {
        return ImmutableMap.copyOf(this.parsers);
    }

    @Override
    public Optional<ComponentModifier> modifier(char identifier) {
        return Optional.ofNullable(this.modifiers.get(identifier));
    }

    @Override
    public Map<Character, ComponentModifier> modifiers() {
        return ImmutableMap.copyOf(this.modifiers);
    }
}
