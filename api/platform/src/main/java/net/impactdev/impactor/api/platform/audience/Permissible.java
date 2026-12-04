package net.impactdev.impactor.api.platform.audience;

import net.kyori.adventure.util.TriState;

public interface Permissible {

    /**
     * Resolves the permission state for the user based on the given permission. Typically, permissions without
     * a direct specification will result in {@link TriState#NOT_SET} whereas actually specified permissions will
     * resolve to {@link TriState#TRUE} or {@link TriState#FALSE}, depending on the specification.
     *
     * @param permission The permission to validate
     * @return The permission state
     * @since 6.0.0
     */
    TriState hasPermission(String permission);

}
