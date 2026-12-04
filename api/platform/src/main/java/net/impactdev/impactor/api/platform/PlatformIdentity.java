package net.impactdev.impactor.api.platform;

import net.impactdev.impactor.api.core.Service;
import net.impactdev.impactor.bootstrap.PrettyPrinter;
import org.jetbrains.annotations.NotNull;

/**
 * Contains identity information about the host platform is currently running on.
 *
 * @since 6.0.0
 */
public interface PlatformIdentity extends PrettyPrinter.IPrettyPrintable {

    /**
     * The name of the platform. This will often be their branding information (Paper, Sponge, Fabric, Neoforge, etc)
     *
     * @return The name of the platform
     * @since 6.0.0
     */
    String name();

    /**
     * The version of the platform. This is not guaranteed to be a valid SemVer version.
     *
     * @return The version of the platform
     * @since 6.0.0
     */
    String version();

    /**
     * The type of platform this instance is running on. This is primarily for those who don't want to parse raw
     * strings to identity server software.
     *
     * @return The type of platform
     * @since 6.0.0
     */
    Type type();

    /**
     * The protocol version of the platform.
     *
     * @return The protocol version of the platform
     * @since 6.0.0
     */
    Protocol protocol();

    /**
     * The platform type Impactor is running on.
     *
     * @since 6.0.0
     */
    enum Type {

        FABRIC("Fabric", Protocol.SERVER),
        NEOFORGE("Neoforge", Protocol.SERVER),
        VELOCITY("Velocity", Protocol.PROXY),
        HYTALE("Hytale", Protocol.SERVER);

        private final String name;
        private final Protocol protocol;

        Type(String name, Protocol protocol) {
            this.name = name;
            this.protocol = protocol;
        }

        public @NotNull String displayName() {
            return this.name;
        }

        public @NotNull Protocol protocol() {
            return this.protocol;
        }
    }

    /**
     * The protocol type Impactor is running on. Implementations may use this information to activate certain
     * features of a {@link Service}.
     *
     * @since 6.0.0
     */
    enum Protocol {
        SERVER,
        PROXY
    }

}
