package net.impactdev.impactor.api.platform.permissions;

import net.kyori.adventure.identity.Identity;
import net.kyori.adventure.util.TriState;
import net.luckperms.api.LuckPerms;
import net.luckperms.api.LuckPermsProvider;
import net.luckperms.api.util.Tristate;

import java.util.Optional;

final class LuckPermsService implements PermissionService {

    private final LuckPerms delegate = LuckPermsProvider.get();

    @Override
    public void construct() {}

    @Override
    public void start() {}

    @Override
    public void shutdown() {}

    @Override
    public TriState hasPermission(Identity identity, String permission) {
        var user = Optional.ofNullable(this.delegate.getUserManager().getUser(identity.uuid()));
        var state = user.map(x -> x.getCachedData().getPermissionData().checkPermission(permission))
                .orElse(Tristate.FALSE);

        return switch (state) {
            case Tristate.TRUE -> TriState.TRUE;
            case Tristate.FALSE -> TriState.FALSE;
            case Tristate.UNDEFINED -> TriState.NOT_SET;
        };
    }
}
