package net.impactdev.impactor.test.economy;

import net.impactdev.impactor.api.economy.EconomyService;
import net.impactdev.impactor.api.economy.accounts.Account;
import net.impactdev.impactor.api.economy.currency.Currency;
import net.impactdev.impactor.api.economy.currency.CurrencyManager;
import net.impactdev.impactor.api.economy.events.EconomyEvents;
import net.impactdev.impactor.api.economy.transactions.EconomyTransaction;
import net.impactdev.impactor.api.economy.transactions.TransactionResult;
import net.impactdev.impactor.impl.economy.EconomyModule;
import net.impactdev.impactor.test.bootstrap.JUnitBootstrapper;
import net.kyori.adventure.key.Key;
import net.kyori.adventure.text.Component;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Assumptions;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.DisplayName;

import java.math.BigDecimal;
import java.util.UUID;

@DisplayName("Economy Service Tests")
public final class EconomyServiceTests {

    private static final Currency DOLLARS = Currency.builder()
            .key(Key.key("impactor", "dollars"))
            .name(Component.text("Dollars"))
            .symbol(Component.text("$"))
            .decimals(2)
            .starting(BigDecimal.ZERO)
            .minimum(BigDecimal.ZERO)
            .maximum(BigDecimal.valueOf(Integer.MAX_VALUE))
            .formatting("")
            .build();

    @BeforeAll
    public static void initialize() {
        EconomyModule module = new EconomyModule(new JUnitBootstrapper());
        module.initialize();

        EconomyEvents.REGISTER_CURRENCY.subscribe(event -> event.register(DOLLARS));
    }

    @DisplayName("Account - Deposit")
    public void deposit() {
        EconomyService service = EconomyService.service();
        CurrencyManager currencies = service.currencies();
        Assumptions.assumeTrue(currencies.currency(DOLLARS.key()).isPresent());

        Account account = service.accounts().getOrCreate(UUID.randomUUID()).join();
        Assertions.assertEquals(BigDecimal.ZERO, account.balance(DOLLARS));

        BigDecimal amount = new BigDecimal("500");
        EconomyTransaction transaction = account.deposit(DOLLARS, amount).join();
        Assertions.assertNotNull(transaction);
        Assertions.assertEquals(TransactionResult.SUCCESS, transaction.result());
        Assertions.assertEquals(amount, account.balance(DOLLARS));
    }
}
