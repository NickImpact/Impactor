package net.impactdev.impactor.bundled.economy.networking;

import net.impactdev.impactor.api.config.KeyedConfiguration;
import net.impactdev.impactor.api.networking.messages.MessageRegistry;
import net.impactdev.impactor.api.platform.Platform;
import net.impactdev.impactor.api.platform.PlatformIdentity;
import net.impactdev.impactor.bundled.economy.config.EconomyServiceConfigKeys;
import net.impactdev.impactor.bundled.economy.networking.messages.TransactionMessage;

record EconomyMessages(Platform platform, KeyedConfiguration config, MessageRegistry.Mutable registry) {

    public void register() {
        if (this.config.get(EconomyServiceConfigKeys.NETWORKING_CONTROLLER) || this.platform.identity().protocol() == PlatformIdentity.Protocol.PROXY) {
            this.registry.register(TransactionMessage.REQUEST, TransactionMessage.Request.CODEC, request -> {
                var payload = request.payload();
                var result = payload.execute().join();

                var message = TransactionMessage.response(request.uuid(), result);

            });

        }

    }

}
