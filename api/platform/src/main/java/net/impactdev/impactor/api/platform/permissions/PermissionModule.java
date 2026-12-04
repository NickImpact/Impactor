package net.impactdev.impactor.api.platform.permissions;

import com.google.auto.service.AutoService;
import net.impactdev.impactor.bootstrap.ImpactorModule;
import net.kyori.adventure.key.Key;

@AutoService(ImpactorModule.class)
public final class PermissionModule implements ImpactorModule {

    @Override
    public Key key() {
        return Key.key("impactor", "permissions");
    }

    @Override
    public void initialize() {

    }
}
