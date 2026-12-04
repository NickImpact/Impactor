package net.impactdev.impactor.api.platform.permissions;

import net.impactdev.impactor.api.core.Service;
import net.kyori.adventure.identity.Identity;
import net.kyori.adventure.util.TriState;

public sealed interface PermissionService extends Service permits LuckPermsService {

    static PermissionService service() {
        return Impactor.services().provide(PermissionService.class);
    }

    /**
     * Evaluates if the target with the given identity has permission for a given node.
     *
     * @param identity The identity of the target
     * @param permission The permission node
     * @return The result of the evaluation
     * @since 6.0.0
     */
    TriState hasPermission(Identity identity, String permission);

}
