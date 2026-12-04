package net.impactdev.impactor.hytale;

import com.hypixel.hytale.server.core.universe.PlayerRef;
import net.kyori.adventure.audience.Audience;
import net.kyori.adventure.text.Component;
import org.jetbrains.annotations.NotNull;

public record HytalePlayer(PlayerRef player) implements Audience {

    @Override
    public void sendMessage(@NotNull Component message) {
        player.sendMessage(HytaleComponentTranslator.adapt(message));
    }
}
