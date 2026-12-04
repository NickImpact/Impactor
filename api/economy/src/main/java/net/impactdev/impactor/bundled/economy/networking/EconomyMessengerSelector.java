package net.impactdev.impactor.bundled.economy.networking;

import net.impactdev.impactor.api.config.KeyedConfiguration;
import net.impactdev.impactor.api.networking.messengers.Messenger;
import net.impactdev.impactor.api.storage.StorageType;
import net.impactdev.impactor.api.storage.StorageTypes;
import net.impactdev.impactor.bootstrap.PrettyPrinter;
import net.impactdev.impactor.bundled.economy.config.EconomyServiceConfigKeys;
import org.slf4j.Logger;

import java.util.HashSet;
import java.util.Set;

record EconomyMessengerSelector(Logger logger, KeyedConfiguration config) {

    private static final Set<StorageType> REMOTE = new HashSet<>();
    static {
        REMOTE.add(StorageTypes.MYSQL);
        REMOTE.add(StorageTypes.MARIADB);
        REMOTE.add(StorageTypes.MONGODB);
        REMOTE.add(StorageTypes.POSTGRESQL);
    }

    Messenger select() {
        var target = this.config.get(EconomyServiceConfigKeys.NETWORKING_METHOD);
        this.logger.info("Loading networking provider... [{}]", target);

        var storage = this.config.get(EconomyServiceConfigKeys.STORAGE_METHOD);
        if (!target.equalsIgnoreCase("none")) {
            if (REMOTE.contains(storage)) {
                PrettyPrinter printer = new PrettyPrinter();
                printer.title("Invalid Storage Type/Networking Provider Combination");
                printer.add("The chosen networking method is not compatible with your selected storage")
                        .add("method. To best support networking, you should use a remote database as")
                        .add("your storage provider. ");
            }
        }
    }

}
