package net.impactdev.impactor.modules.audience;

import net.impactdev.impactor.api.platform.audience.User;
import net.kyori.adventure.identity.Identity;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.util.TriState;
import org.spongepowered.math.vector.Vector3d;
import org.spongepowered.math.vector.Vector3f;

import java.util.Locale;

public record ImpactorUser(Identity identity, Component name, Locale locale) implements User {

    @Override
    public Component name() {
        return this.name;
    }

    @Override
    public boolean online() {
        return false;
    }

    @Override
    public Locale locale() {
        return this.locale;
    }

    @Override
    public Vector3d position() {
        return null;
    }

    @Override
    public Vector3f rotation() {
        return null;
    }

    @Override
    public TriState hasPermission(String permission) {
        return null;
    }

}
