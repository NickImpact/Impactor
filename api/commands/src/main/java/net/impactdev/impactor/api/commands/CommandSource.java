package net.impactdev.impactor.api.commands;

import net.impactdev.impactor.api.platform.audience.Permissible;
import net.kyori.adventure.audience.ForwardingAudience;
import net.kyori.adventure.identity.Identified;
import net.kyori.adventure.util.TriState;

/**
 * Represents a reference to some sort of subject capable of sending commands.
 *
 * @since 6.0.0
 */
public interface CommandSource extends ForwardingAudience.Single, Identified, Permissible {

    @Override
    @SuppressWarnings("OverrideOnly")
    default TriState hasPermission(String permission) {
        if (this.audience() instanceof Permissible permissible) {
            return permissible.hasPermission(permission);
        }

        // Only permissible sources will be able to have permissions attached to them, assume
        // operator status for all other sources
        return TriState.TRUE;
    }

}
