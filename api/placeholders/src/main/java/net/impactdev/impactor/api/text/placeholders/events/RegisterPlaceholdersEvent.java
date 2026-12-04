package net.impactdev.impactor.api.text.placeholders.events;

import net.impactdev.impactor.api.text.placeholders.PlaceholderParser;
import net.kyori.adventure.key.Key;

import java.util.Map;

public interface RegisterPlaceholdersEvent {

    /**
     *
     * @param key
     * @param parser
     * @return
     * @since 6.0.0
     */
    default RegisterPlaceholdersEvent register(Key key, PlaceholderParser parser) {
        return register(Map.of(key, parser));
    }

    /**
     *
     * @param parsers
     * @return
     * @since 6.0.0
     */
    RegisterPlaceholdersEvent register(Map<Key, PlaceholderParser> parsers);

}
