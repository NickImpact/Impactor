package net.impactdev.impactor.api.scoreboards.text;

import net.kyori.adventure.audience.Audience;
import net.kyori.adventure.text.Component;

@FunctionalInterface
public interface ComponentResolver {

    Component resolve(Audience audience);

}
