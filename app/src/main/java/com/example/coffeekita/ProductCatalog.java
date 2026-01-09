package com.example.coffeekita;

/**
 * Data produk (nama, harga, gambar) dipusatkan di sini biar gampang dipakai
 * dari Dashboard / Product List / Product Detail.
 *
 * NOTE: Ini sengaja dibuat sederhana (switch-case) karena untuk tugas.
 */
public class ProductCatalog {

    private ProductCatalog() {
        // utility class
    }

    /**
     * Harga sesuai permintaan kamu (Rupiah).
     */
    public static int getPrice(String name) {
        if (name == null) return 0;

        switch (name) {
            case "Cappuccino":
            case "Cappucino":
                return 25000;
            case "Mocha":
                return 27000;
            case "Americano":
                return 24000;
            case "Espresso":
                return 25000;
            case "Butterscotch Iced Coffee":
                return 30000;
            case "Brown Sugar Iced Coffee":
                return 28000;
            default:
                return 0;
        }
    }

    /**
     * Gambar berdasarkan drawable yang sudah ada di project.
     */
    public static int getImageRes(String name) {
        if (name == null) return 0;

        switch (name) {
            case "Cappuccino":
            case "Cappucino":
                return R.drawable.cappuccino;
            case "Mocha":
                return R.drawable.mocha;
            case "Americano":
                return R.drawable.americano;
            case "Espresso":
                return R.drawable.espresso;
            case "Butterscotch Iced Coffee":
                return R.drawable.butterscotchicedcoffee;
            case "Brown Sugar Iced Coffee":
                return R.drawable.brownsugaricedcoffee;
            default:
                return 0;
        }
    }

    /**
     * Helper: bikin CartItem dari nama produk.
     */
    public static CartItem toCartItem(String name, int quantity) {
        int price = getPrice(name);
        int image = getImageRes(name);
        return new CartItem(name, price, quantity, image);
    }
}
