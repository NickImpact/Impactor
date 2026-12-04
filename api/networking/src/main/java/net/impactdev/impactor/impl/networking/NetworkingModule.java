package net.impactdev.impactor.impl.networking;

import com.google.auto.service.AutoService;
import net.impactdev.impactor.api.networking.messengers.MessengerFactory;
import net.impactdev.impactor.bootstrap.ImpactorBootstrapper;
import net.impactdev.impactor.bootstrap.ImpactorModule;
import net.impactdev.impactor.impl.networking.messengers.ImpactorMessengerFactory;
import org.checkerframework.checker.nullness.qual.MonotonicNonNull;
import org.slf4j.LoggerFactory;

@AutoService(ImpactorModule.class)
public final class NetworkingModule extends ImpactorModule {

    @MonotonicNonNull
    private static MessengerFactory MESSENGER_FACTORY;

    public NetworkingModule(ImpactorBootstrapper bootstrapper) {
        super(bootstrapper, LoggerFactory.getLogger("impactor/networking"));
    }

    @Override
    public void initialize() {
        MESSENGER_FACTORY = new ImpactorMessengerFactory(this.logger);
    }

    public static MessengerFactory getMessengerFactory() {
        if (MESSENGER_FACTORY == null) {
            throw new IllegalStateException("Messenger factory not yet initialized");
        }

        return MESSENGER_FACTORY;
    }
}