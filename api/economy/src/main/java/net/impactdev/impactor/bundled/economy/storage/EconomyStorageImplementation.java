package net.impactdev.impactor.bundled.economy.storage;

import net.impactdev.impactor.api.economy.accounts.Account;
import net.impactdev.impactor.api.economy.currency.Currency;
import net.impactdev.impactor.api.economy.transactions.EconomyTransaction;
import net.impactdev.impactor.api.storage.connections.StorageConnection;
import net.impactdev.impactor.bundled.economy.accounts.AccountSnapshot;
import net.impactdev.impactor.bundled.economy.transactions.TransactionRequest;
import org.jspecify.annotations.Nullable;

import java.util.Set;
import java.util.UUID;

public interface EconomyStorageImplementation extends StorageConnection {

    /**
     * Gets or creates an account using the given uuid and currency definition. The UUID
     * provided should be the ID of the target account holder.
     *
     * @param uuid     The unique ID of the account holder
     * @return The existing account, or a freshly created account
     * @throws Exception If any unexpected transaction error occurs during the query/write process
     * @since 6.0.0
     */
    Account account(UUID uuid) throws Exception;

    /**
     * Processes a transaction request against the
     *
     * @return A captured transaction which validates
     * @throws Exception If any unexpected transaction error occurs during the write process
     * @since 6.0.0
     */
    EconomyTransaction transact(TransactionRequest request) throws Exception;

    /**
     * Attempts to delete an account defined by the UUID and currency definitions. If an
     * account does not exist for the definition, this call will act as a no-op.
     *
     * @param uuid     The unique ID of the account holder
     * @throws Exception If any unexpected transaction error occurs during the query/write process
     * @since 6.0.0
     */
    void delete(UUID uuid) throws Exception;

    /**
     *
     *
     * @param currency
     * @param limit
     * @return
     * @throws Exception
     * @since 6.0.0
     */
    Set<AccountSnapshot> best(Currency currency, int limit) throws Exception;

    /**
     *
     *
     * @param account
     * @param currency
     * @param limit
     * @return
     * @throws Exception
     * @since 6.0.0
     */
    Set<EconomyTransaction> transactions(UUID account, @Nullable Currency currency, int limit) throws Exception;
}
