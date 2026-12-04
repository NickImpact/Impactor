package net.impactdev.impactor.bundled.economy.currency;

import net.impactdev.impactor.api.economy.currency.Currency;
import net.impactdev.impactor.api.economy.currency.CurrencyProperties;
import net.impactdev.impactor.api.text.ComponentProcessor;
import net.kyori.adventure.key.Key;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.minimessage.MiniMessage;
import net.kyori.adventure.text.minimessage.tag.resolver.TagResolver;
import org.jetbrains.annotations.NotNull;

import java.math.BigDecimal;
import java.util.Locale;

public record ImpactorCurrency(Key key, Component name, CurrencyProperties properties, Component symbol) implements Currency {

    @Override
    public Component format(@NotNull BigDecimal amount, boolean condensed, @NotNull Locale locale) {
        TagResolver resolver = this.createTagResolver(amount, locale);
        ComponentProcessor processor = ComponentProcessor.mini(MiniMessage.builder()
                .tags(TagResolver.standard())
                .tags(resolver)
                .build()
        );

        return processor.parse(this.properties.formatter());
    }

    public static final class ImpactorCurrencyBuilder implements Builder {

        private Key key;
        private Component name;
        private Component symbol;
        private BigDecimal starting;
        private int decimals;
        private String format;
        private BigDecimal minimum;
        private BigDecimal maximum;

        @Override
        public Builder key(@NotNull Key key) {
            this.key = key;
            return this;
        }

        @Override
        public Builder name(@NotNull Component name) {
            this.name = name;
            return this;
        }

        @Override
        public Builder symbol(@NotNull Component symbol) {
            this.symbol = symbol;
            return this;
        }

        @Override
        public Builder starting(@NotNull BigDecimal amount) {
            this.starting = amount;
            return this;
        }

        @Override
        public Builder decimals(int decimals) {
            this.decimals = decimals;
            return this;
        }

        @Override
        public Builder formatting(@NotNull String format) {
            this.format = format;
            return this;
        }

        @Override
        public Builder minimum(@NotNull BigDecimal minimum) {
            this.minimum = minimum;
            return this;
        }

        @Override
        public Builder maximum(@NotNull BigDecimal maximum) {
            this.maximum = maximum;
            return this;
        }

        @Override
        public Builder boundaries(@NotNull BigDecimal min, @NotNull BigDecimal max) {
            this.minimum = min;
            this.maximum = max;

            return this;
        }

        @Override
        public Currency build() {
            return new ImpactorCurrency(
                    this.key,
                    this.name,
                    new ImpactorCurrencyProperties(
                            this.decimals,
                            this.format,
                            this.starting,
                            this.minimum,
                            this.maximum
                    ),
                    this.symbol
            );
        }
    }

}
