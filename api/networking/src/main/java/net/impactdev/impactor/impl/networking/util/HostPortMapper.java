package net.impactdev.impactor.impl.networking.util;

import com.google.common.net.HostAndPort;

public final class HostPortMapper {

    public static HostAndPort create(String address) {
        return HostAndPort.fromString(address);
    }

}
