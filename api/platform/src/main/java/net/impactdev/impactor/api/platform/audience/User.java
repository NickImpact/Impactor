package net.impactdev.impactor.api.platform.audience;

import net.kyori.adventure.audience.Audience;
import net.kyori.adventure.identity.Identified;
import net.kyori.adventure.identity.Identity;
import net.kyori.adventure.pointer.Pointers;
import net.kyori.adventure.pointer.PointersSupplier;
import net.kyori.adventure.text.Component;
import org.jetbrains.annotations.NotNull;
import org.spongepowered.math.vector.Vector3d;
import org.spongepowered.math.vector.Vector3f;

import java.util.Locale;
import java.util.UUID;

/**
 * A user is a simple mirror targeting a player connected to the server.
 *
 * @since 6.0.0
 */
public interface User extends Audience, Identified, Permissible {

    /**
     * A set of pointers that can be supplied for any given {@link User} instance. Note that this
     * implementation ignores {@link Identity#NAME} in favor of {@link Identity#DISPLAY_NAME}.
     *
     * @since 6.0.0
     */
    PointersSupplier<User> POINTERS = PointersSupplier.<User>builder()
            .resolving(Identity.UUID, User::uuid)
            .resolving(Identity.DISPLAY_NAME, User::name)
            .resolving(Identity.LOCALE, User::locale)
            .build();

    /**
     * Specifies the UUID of the user represented by this instance.
     *
     * @return The UUID of the user
     * @since 6.0.0
     */
    default UUID uuid() {
        return this.identity().uuid();
    }

    /**
     * The name of the user.
     *
     * @return The name of the user
     * @since 6.0.0
     */
    Component name();

    /**
     * Specifies if the user is online.
     *
     * @return True if the user is online, false otherwise
     * @since 6.0.0
     */
    boolean online();

    /**
     * The locale of the user.
     *
     * @return The locale of the user
     * @since 6.0.0
     */
    Locale locale();

    /**
     * The current position of the user, or {@link Vector3d#ZERO} if the user is not online.
     *
     * @return The position of the user
     * @since 6.0.0
     */
    Vector3d position();

    /**
     * The current rotation of the user, or {@link Vector3f#ZERO} if the user is not online.
     *
     * @return The rotation of the user
     * @since 6.0.0
     */
    Vector3f rotation();

    @Override
    @NotNull
    default Pointers pointers() {
        return POINTERS.view(this);
    }

}
