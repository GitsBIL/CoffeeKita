package com.example.coffeekita;

import java.util.ArrayList;

public class CartStore {
    // Penyimpanan cart global (simple untuk tugas)
    public static ArrayList<CartItem> items = new ArrayList<>();

    // tambah item ke cart (kalau sudah ada, tambah qty)
    public static void add(CartItem newItem) {
        for (CartItem item : items) {
            if (item.getName().equals(newItem.getName())) {
                item.setQuantity(item.getQuantity() + newItem.getQuantity());
                return;
            }
        }
        items.add(newItem);
    }

    public static boolean isEmpty() {
        return items.isEmpty();
    }
}
