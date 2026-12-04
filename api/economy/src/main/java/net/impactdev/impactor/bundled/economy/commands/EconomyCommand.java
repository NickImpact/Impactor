package net.impactdev.impactor.bundled.economy.commands;

import net.impactdev.impactor.api.commands.CommandSource;
import net.impactdev.impactor.api.economy.EconomyService;
import net.impactdev.impactor.api.economy.accounts.Account;
import net.impactdev.impactor.api.economy.currency.Currency;
import net.impactdev.impactor.bundled.economy.placeholders.EconomyPointers;
import net.kyori.adventure.identity.Identified;
import net.kyori.adventure.pointer.Pointers;
import org.incendo.cloud.annotations.Argument;
import org.incendo.cloud.annotations.Command;
import org.incendo.cloud.annotations.CommandDescription;
import org.incendo.cloud.annotations.Permission;
import org.incendo.cloud.annotations.processing.CommandContainer;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.Optional;

@CommandContainer
@Permission("impactor.commands.economy.base")
public final class EconomyCommand {

    @Command("economy|eco balance [currency]")
    @Permission("impactor.commands.economy.balance")
    @CommandDescription("Fetches the balance of the source or identified target")
    public void balance(final @NotNull CommandSource source, @Nullable @Argument("currency") Currency currency) {
        this.balance(source, currency, null);
    }

    @Command("economy|eco balance [currency] [target]")
    @Permission("impactor.commands.economy.balance.other")
    @CommandDescription("Fetches the balance of the source or identified target")
    public void balance(final @NotNull CommandSource source, @Nullable @Argument("currency") Currency currency, @Nullable @Argument("target") Identified target) {
        EconomyService service = EconomyService.service();
        Currency curr = Optional.ofNullable(currency).orElse(service.currencies().primary());
        Identified view = Optional.ofNullable(target).orElse(source);

        Account account = service.accounts().getOrCreate(view.identity().uuid()).join();
        Pointers pointers = Pointers.builder()
                .withStatic(EconomyPointers.ACCOUNT, account)
                .withStatic(EconomyPointers.CURRENCY, curr)
                .build();

        Translations.ECONOMY_BALANCE.send(source, pointers);
    }
}
