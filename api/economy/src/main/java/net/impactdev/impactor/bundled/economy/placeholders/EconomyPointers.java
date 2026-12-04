package net.impactdev.impactor.bundled.economy.placeholders;

import net.impactdev.impactor.api.economy.accounts.Account;
import net.impactdev.impactor.api.economy.currency.Currency;
import net.kyori.adventure.key.Key;
import net.kyori.adventure.pointer.Pointer;

public final class EconomyPointers {

    public static final Pointer<Account> ACCOUNT = Pointer.pointer(Account.class, Key.key("impactor:account"));

    public static final Pointer<Currency> CURRENCY = Pointer.pointer(Currency.class, Key.key("impactor:currency"));

}
