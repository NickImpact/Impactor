package net.impactdev.impactor.api.text.placeholders.events;

import net.impactdev.impactor.api.text.placeholders.modifiers.ComponentModifier;

import java.util.Map;

/**
 * @since 6.0.0
 */
public interface RegisterComponentModifiersEvent {

    /**
     *
     * @param modifier
     * @return
     * @since 6.0.0
     */
    default RegisterComponentModifiersEvent register(char key, ComponentModifier modifier) {
        return register(Map.of(key, modifier));
    }

    /**
     *
     * @param modifiers
     * @return
     * @since 6.0.0
     */
    RegisterComponentModifiersEvent register(Map<Character, ComponentModifier> modifiers);

}
