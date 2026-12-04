package net.impactdev.impactor.bundled.economy.networking.events;

import net.impactdev.impactor.api.economy.accounts.Account;

/**
 * Fired when the networking service receives an update from the control server, indicating a cached account
 * should be updated to the new incoming data.
 *
 * @since 6.0.0
 */
public interface AccountUpdateEvent {

    /**
     *
     *
     * @param account
     * @since 6.0.0
     */
    void onUpdate(Account account);

}
