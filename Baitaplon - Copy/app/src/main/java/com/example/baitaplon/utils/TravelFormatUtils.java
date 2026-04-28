package com.example.baitaplon.utils;

import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Locale;

public final class TravelFormatUtils {

    private TravelFormatUtils() {
    }

    public static String formatCurrency(double value) {
        return newCurrencyFormatter().format(Math.round(value)) + " VND";
    }

    public static String formatCurrencyFromThousands(double value) {
        return formatCurrency(value);
    }

    public static String formatRating(double value) {
        return String.format(Locale.US, "%.1f/10", value);
    }

    private static DecimalFormat newCurrencyFormatter() {
        DecimalFormatSymbols symbols = new DecimalFormatSymbols(Locale.US);
        symbols.setGroupingSeparator('.');
        return new DecimalFormat("#,###", symbols);
    }
}
