package net.impactdev.impactor.api.text.placeholders.modifiers;

import net.kyori.adventure.text.Component;
import org.jetbrains.annotations.NotNull;

public enum ComponentModifiers implements ComponentModifier {

    SPACE_BEFORE('p') {
        @Override
        public @NotNull Component modify(@NotNull final Component component) {
            return Component.space().append(component);
        }
    },
    SPACE_AFTER('s') {
        @Override
        public @NotNull Component modify(@NotNull final Component component) {
            return component.append(Component.space());
        }
    };

    private final char key;

    ComponentModifiers(final char key) {
        this.key = key;
    }

    public char key() {
        return this.key;
    }

}
