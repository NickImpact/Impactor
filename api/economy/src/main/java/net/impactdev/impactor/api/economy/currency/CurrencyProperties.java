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

import java.math.BigDecimal;

/**
 *
 *
 * @since 6.0.0
 */
public interface CurrencyProperties {

    /**
     *
     * @return
     * @since 6.0.0
     */
    String formatter();

    /**
     * Indicates how many decimal places should be used when formatting the number for this
     * currency. These decimal places will always be present, whether needed or unneeded.
     * For instance, for US currency, we would have a value of 2 to indicate a value
     * such as $0.00.
     *
     * @return The number of decimal places used to format a number
     * @since 6.0.0
     */
    int decimals();

    /**
     * Specifies the starting balance for an account when considering this currency.
     *
     * @return The starting balance for an account
     * @since 6.0.0
     */
    BigDecimal starting();

    /**
     * Specifies the lowest an account can go in consideration of this currency.
     *
     * @return The lowest balance an account can go
     * @since 6.0.0
     */
    BigDecimal minimum();

    /**
     * Specifies the highest an account can ever reach in consideration of this currency.
     *
     * @return The highest balance an account can ever reach
     * @since 6.0.0
     */
    BigDecimal maximum();

}
