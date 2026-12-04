package net.impactdev.impactor.api.mail.filters;

import com.google.common.base.Preconditions;
import org.jetbrains.annotations.Nullable;

import java.time.Instant;
import java.util.Arrays;
import java.util.Collection;
import java.util.UUID;

public final class MailFilters {

    public static MailFilter createSenderFilter(final boolean includeServer, final UUID... targets) {
        return createSenderFilter(includeServer, Arrays.asList(targets));
    }

    public static MailFilter createSenderFilter(final boolean includeServer, final Collection<UUID> players) {
        return m -> m.sender().map(players::contains).orElse(includeServer);
    }

    public static MailFilter createDateFilter(@Nullable final Instant after, @Nullable final Instant before) {
        Preconditions.checkArgument(after != null || before != null);
        final Instant iAfter = after == null ? Instant.ofEpochMilli(0) : after;
        final Instant iBefore = before == null ? Instant.now() : before;

        return m -> iAfter.isBefore(m.timestamp()) && iBefore.isAfter(m.timestamp());
    }
}
