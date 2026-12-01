package co.com.choucair.saucedemo.utils;

import java.math.BigDecimal;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Conversión de textos de precio (por ejemplo "$29.99" o "Item total: $39.98") a valores numéricos.
 */
public final class Prices {

    private static final Pattern AMOUNT = Pattern.compile("\\d+(\\.\\d+)?");

    private Prices() {
    }

    public static BigDecimal parse(String text) {
        Matcher matcher = AMOUNT.matcher(text);
        if (!matcher.find()) {
            throw new IllegalArgumentException("No se encontró un valor numérico en: " + text);
        }
        return new BigDecimal(matcher.group());
    }
}
