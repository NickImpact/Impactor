/*
 * This file is part of Impactor, licensed under the MIT License (MIT).
 *
 * Copyright (c) 2018-2025 NickImpact
 *
 * Permission is hereby granted, free of charge, to any person obtaining a copy
 * of this software and associated documentation files (the "Software"), to deal
 * in the Software without restriction, including without limitation the rights
 * to use, copy, modify, merge, publish, distribute, sublicense, and/or sell
 * copies of the Software, and to permit persons to whom the Software is
 * furnished to do so, subject to the following conditions:
 *
 * The above copyright notice and this permission notice shall be included in
 * all copies or substantial portions of the Software.
 *
 * THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR
 * IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY,
 * FITNESS FOR A PARTICULAR PURPOSE AND NONINFRINGEMENT. IN NO EVENT SHALL THE
 * AUTHORS OR COPYRIGHT HOLDERS BE LIABLE FOR ANY CLAIM, DAMAGES OR OTHER
 * LIABILITY, WHETHER IN AN ACTION OF CONTRACT, TORT OR OTHERWISE, ARISING FROM,
 * OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS IN
 * THE SOFTWARE.
 *
 */

package net.impactdev.impactor.api.economy.currency;

import com.google.common.base.Strings;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import net.impactdev.impactor.api.economy.accounts.Account;
import net.kyori.adventure.key.Key;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.minimessage.tag.Tag;
import net.kyori.adventure.text.minimessage.tag.resolver.Placeholder;
import net.kyori.adventure.text.minimessage.tag.resolver.TagResolver;
import org.jetbrains.annotations.Contract;

import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Locale;

import static net.kyori.adventure.text.Component.text;

/**
 * Represents an identifiable source of currency to an {@link Account}. A currency is bundled with information
 * pertaining to its particular identifier, as well as how to display and configure a newly created Account.
 *
 * @since 5.0.0
 */
public interface Currency {

    /**
     * A key used to represent the currency. This key should be unique to any other
     * registered currency and will be used for details such as data management.
     *
     * @return A key representing the currency
     * @since 5.0.0
     */
    Key key();

    /**
     * Specifies naming rules for this currency. This namely pertains to the difference between
     * singular and plural values for an Account's balance.
     *
     * @return Naming rules for the currency
     * @since 6.0.0
     */
    Component name();

    /**
     * Specifies the symbol that should be used to represent the currency when formatting
     * in condensed mode.
     *
     * @return A symbol for this currency
     * @since 5.0.0
     */
    Component symbol();

    /**
     * Specifies properties about the currency.
     *
     * @return Properties about the currency.
     * @since 6.0.0
     */
    CurrencyProperties properties();

    /**
     * Creates a generic {@link TagResolver} for users of MiniMessage, which may wish to display a currency
     * using the given amount and locale.
     *
     * @param amount The amount which represents the accounts balance.
     * @param locale The locale used to display the given amount
     * @return A TagResolver bundling the relative components of the currency + formatting.
     * @since 6.0.0
     */
    default TagResolver createTagResolver(final BigDecimal amount, final Locale locale) {
        var format = "#,##0";
        if (this.properties().decimals() > 0) {
            format += "." + Strings.repeat("#", this.properties().decimals());
        }

        DecimalFormat formatter = new DecimalFormat(format, new DecimalFormatSymbols(locale));
        return TagResolver.builder()
                .resolver(Placeholder.component("balance", text(formatter.format(amount))))
                .resolver(Placeholder.component("key", text(this.key().asString())))
                .tag("symbol", Tag.selfClosingInserting(this.symbol()))
                .tag("name", (args, context) -> Tag.selfClosingInserting(this.name()))
                .build();
    }

    /**
     * Formats a {@link BigDecimal} into the currency's formatting pattern, following the root locale standards
     * set forth by the JVM for decimal formatting.
     *
     * @param amount A {@link BigDecimal} representing some form of monetary value
     * @return A component representing the amount formatted into this currency's locale scheme
     * @since 6.0.0
     */
    default Component format(final BigDecimal amount) {
        return this.format(amount, Locale.ROOT);
    }

    /**
     * Formats a {@link BigDecimal} into the currency's formatting pattern, following the locale standards
     * of the given locale for decimal formatting.
     *
     * @param amount A {@link BigDecimal} representing some form of monetary value
     * @return A component representing the amount formatted into this currency's locale scheme
     * @since 6.0.0
     */
    Component format(final BigDecimal amount, final Locale locale);

    static Builder builder() {
        return Impactor.registry().require(Builder.class);
    }

    interface Builder  {

        /**
         * The unique key that will be used to describe this currency. A key is the primary means of uniquely
         * identifying a particular currency from another. This allows currencies to share the same name, yet
         * co-exist with one another so long as their key is different.
         *
         * @param key The key to identify this currency
         * @return This builder
         */
        @CanIgnoreReturnValue
        @Contract("_ -> this")
        Builder key(final Key key);

        /**
         * Sets the name of the currency to the given component
         *
         * @param name The name of the currency
         * @return This builder
         */
        @CanIgnoreReturnValue
        @Contract("_ -> this")
        Builder name(final Component name);

        /**
         * Specifies the symbol used by this currency. For American dollars, this would be the $ symbol.
         *
         * @param symbol The symbol to represent the currency
         * @return This builder
         */
        @CanIgnoreReturnValue
        @Contract("_ -> this")
        Builder symbol(final Component symbol);

        /**
         * Specifies the starting balance of an account generated for this currency. Additionally, accounts that
         * are reset will be set back to this amount.
         *
         * @param amount The amount for accounts to start with
         * @return This builder
         */
        @CanIgnoreReturnValue
        @Contract("_ -> this")
        Builder starting(final BigDecimal amount);

        /**
         * Specifies the number of decimals allowed when displaying this currency.
         *
         * @param decimals The number of decimal points to allow
         * @return This builder
         */
        @CanIgnoreReturnValue
        @Contract("_ -> this")
        Builder decimals(final int decimals);

        /**
         * Specifies the formatting technique to use for this Currency. This should be a MiniMessage compatible
         * string.
         *
         * <p>Internally, the parser for a currency will supply placeholders for the currency and the balance
         * that is being formatted. These placeholders are typically:
         * <ul>
         *     <li>symbol - The symbol used by the currency</li>
         *     <li>currency - The name of the currency, formatted by plural rules</li>
         *     <li>amount - The amount of currency being formatted</li>
         * </ul>
         * </p>
         *
         * @param format A MiniMessage compatible string to supply the format
         * @return This builder
         */
        @CanIgnoreReturnValue
        @Contract("_ -> this")
        Builder formatting(final String format);

        /**
         * The minimum balance an account can hold. Balances are not able to go beyond this value. By default,
         * this value will typically be 0.
         *
         * @param minimum The minimum balance of an account bound to this currency
         * @return This builder
         */
        @CanIgnoreReturnValue
        @Contract("_ -> this")
        Builder minimum(final BigDecimal minimum);

        /**
         * The maximum balance an account can ever reach. Balances are not able to go beyond this value. By default,
         * this will typically be 1 trillion.
         *
         * @param maximum The maximum balance of an account bound to this currency
         * @return This builder
         */
        @CanIgnoreReturnValue
        @Contract("_ -> this")
        Builder maximum(final BigDecimal maximum);

        /**
         * Sets the minimum and maximum balance an account will be limited to.
         *
         * @param min The minimum balance of an account bound to this currency
         * @param max The maximum balance of an account bound to this currency
         * @return This builder
         */
        @CanIgnoreReturnValue
        @Contract("_,_ -> this")
        Builder boundaries(final BigDecimal min, final BigDecimal max);

        Currency build();

    }

}
