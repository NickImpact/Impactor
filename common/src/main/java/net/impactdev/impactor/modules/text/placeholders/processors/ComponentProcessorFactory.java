package net.impactdev.impactor.modules.text.placeholders.processors;

import net.impactdev.impactor.api.text.ComponentProcessor;
import net.kyori.adventure.text.minimessage.MiniMessage;

public final class ComponentProcessorFactory implements ComponentProcessor.Factory {
    @Override
    public ComponentProcessor mini() {
        return new MiniMessageProcessor(MiniMessage.miniMessage());
    }

    @Override
    public ComponentProcessor mini(MiniMessage delegate) {
        return new MiniMessageProcessor(delegate);
    }
}
