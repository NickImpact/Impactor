package net.impactdev.impactor.bundled.economy.accounts;

import com.github.benmanes.caffeine.cache.AsyncLoadingCache;
import com.github.benmanes.caffeine.cache.Caffeine;
import net.impactdev.impactor.api.economy.accounts.Account;
import net.impactdev.impactor.api.economy.accounts.AccountManager;
import net.impactdev.impactor.api.economy.currency.Currency;
import net.impactdev.impactor.bundled.economy.networking.EconomyNetworkingService;
import net.impactdev.impactor.bundled.economy.storage.EconomyStorage;

import java.util.Optional;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.TimeUnit;

public final class ImpactorAccountManager implements AccountManager {

    private final EconomyStorage storage;
    private final EconomyNetworkingService networking;
    private final AsyncLoadingCache<UUID, Account> accounts;

    public ImpactorAccountManager(final EconomyStorage storage, final EconomyNetworkingService networking) {
        this.storage = storage;
        this.networking = networking;

        this.accounts = Caffeine.newBuilder()
                .expireAfterAccess(5, TimeUnit.MINUTES)
                .buildAsync((key, executor) -> this.storage.getOrCreate(key));
    }

    @Override
    public Optional<Account> tryGetNow(UUID uuid) {
        var sync = this.accounts.synchronous();
        return Optional.ofNullable(sync.getIfPresent(uuid));
    }

    @Override
    public CompletableFuture<Account> getOrCreate(UUID uuid) {
        return this.accounts.get(uuid);
    }

    @Override
    public CompletableFuture<Void> delete(UUID uuid) {
        return this.storage.delete(uuid).thenAccept(ignore -> this.accounts.synchronous().invalidate(uuid));
    }

    @Override
    public CompletableFuture<Set<AccountSnapshot>> best(Currency currency, int limit) {
        return this.storage.best(currency, limit);
    }
}
