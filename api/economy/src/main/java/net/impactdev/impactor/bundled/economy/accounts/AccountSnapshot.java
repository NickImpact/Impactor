package net.impactdev.impactor.bundled.economy.accounts;

import net.impactdev.impactor.api.economy.currency.Currency;

import java.math.BigDecimal;
import java.util.UUID;

public record AccountSnapshot(UUID owner, Currency currency, BigDecimal balance) { }
