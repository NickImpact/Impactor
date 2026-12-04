package net.impactdev.impactor.hytale;

import com.hypixel.hytale.common.util.java.ManifestUtil;
import net.impactdev.impactor.api.platform.Platform;
import org.jetbrains.annotations.NotNull;

public final class HytalePlatform implements Platform {
    @Override
    public @NotNull Platform.Type type() {
        return Type.HYTALE;
    }

    @Override
    public @NotNull Platform.Details details() {
        return new Details(
                "Hytale",
                ManifestUtil.getImplementationVersion()
        );
    }
}
