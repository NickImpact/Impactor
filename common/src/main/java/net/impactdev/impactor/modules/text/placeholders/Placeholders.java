package net.impactdev.impactor.modules.text.placeholders;

import net.impactdev.impactor.modules.audience.ImpactorServer;
import net.kyori.adventure.identity.Identity;
import net.kyori.adventure.key.Key;
import net.kyori.adventure.text.Component;

import java.util.Optional;

public interface Placeholders {

    Placeholder UUID = new Placeholder(
            impactor("uuid"),
            (viewer, args, ctx) -> Optional.ofNullable(viewer)
                    .or(() -> Optional.of(ImpactorServer.INSTANCE))
                    .flatMap(x -> x.get(Identity.UUID))
                    .map(uuid -> Component.text(uuid.toString()))
                    .orElse(Component.empty())
    );

    Placeholder NAME = new Placeholder(
            impactor("name"),
            (viewer, args, ctx) -> Optional.ofNullable(viewer)
                    .or(() -> Optional.of(ImpactorServer.INSTANCE))
                    .flatMap(x -> x.get(Identity.DISPLAY_NAME))
                    .orElse(Component.empty())
    );

    static Key impactor(String path) {
        return Key.key("impactor", path);
    }
}
