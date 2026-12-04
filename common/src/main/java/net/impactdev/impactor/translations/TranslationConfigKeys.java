package net.impactdev.impactor.translations;

import net.impactdev.impactor.api.config.key.ConfigKey;
import net.impactdev.impactor.api.core.utility.DataSize;
import net.impactdev.impactor.api.core.utility.Time;

import static net.impactdev.impactor.api.config.key.ConfigKeyFactory.*;

public final class TranslationConfigKeys {

    public static final ConfigKey<Boolean> AUTO_INSTALL = booleanKey("auto-install", true);
    public static final ConfigKey<Long> MAX_CACHE_AGE = key(adapter -> {
        Time time = new Time(adapter.getString("max-cache-age", "24h"));
        return time.getTime();
    });
    public static final ConfigKey<Long> MAX_BUNDLE_SIZE = key(adapter -> {
        String input = adapter.getString("max-bundle-size", "1MB");

        return DataSize.parse(input).toBytes();
    });


}
