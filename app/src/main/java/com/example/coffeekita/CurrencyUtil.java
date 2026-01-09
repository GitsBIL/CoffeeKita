package com.example.coffeekita;

import java.text.NumberFormat;
import java.util.Locale;

/**
 * Utility sederhana untuk format Rupiah.
 * Dipakai di Cart, Dashboard, dan Detail Product.
 */
public class CurrencyUtil {

    private CurrencyUtil() {
        // utility class
    }

    /**
     * Format angka menjadi tampilan Rupiah.
     * Contoh: 25000 -> "Rp 25.000"
     */
    public static String formatRupiah(int amount) {
        Locale indo = new Locale("in", "ID");
        NumberFormat nf = NumberFormat.getNumberInstance(indo);
        return "Rp " + nf.format(amount);
    }
}
