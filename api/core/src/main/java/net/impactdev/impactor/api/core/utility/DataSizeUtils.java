package net.impactdev.impactor.api.core.utility;

import org.jetbrains.annotations.Nullable;

import java.util.regex.Pattern;

public final class DataSizeUtils {

    /**
     * The pattern for parsing.
     */
    public static final Pattern PATTERN = Pattern.compile("^([+\\-]?\\d+)([a-zA-Z]{0,2})$");

    public static DataUnit determineDataUnit(String suffix, @Nullable DataUnit defaultUnit) {
        DataUnit defaultUnitToUse = (defaultUnit != null ? defaultUnit : DataUnit.BYTES);
        return (suffix != null && suffix.length() > 0) ? DataUnit.fromSuffix(suffix) : defaultUnitToUse;
    }

}
