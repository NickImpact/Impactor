package net.impactdev.impactor.bundled.economy.currency;

import net.impactdev.impactor.api.economy.currency.CurrencyProperties;

import java.math.BigDecimal;

public record ImpactorCurrencyProperties(
        int decimals,
        String formatter,
        BigDecimal starting,
        BigDecimal minimum,
        BigDecimal maximum
) implements CurrencyProperties {

}
