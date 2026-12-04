package net.impactdev.impactor.modules.audience;

import net.impactdev.impactor.api.commands.CommandSource;
import net.kyori.adventure.audience.Audience;
import net.kyori.adventure.identity.Identity;

public final class ImpactorCommandSource implements CommandSource {
    @Override
    public Audience audience() {
        return null;
    }

    @Override
    public Identity identity() {
        return null;
    }
}
