package com.example.coffeekita;

public class CartItem {

    private String name;
    private int price;
    private int quantity;
    private int imageRes;

    public CartItem(String name, int price, int quantity, int imageRes) {
        this.name = name;
        this.price = price;
        this.quantity = quantity;
        this.imageRes = imageRes;
    }

    // ===== GETTER =====
    public String getName() {
        return name;
    }

    public int getPrice() {
        return price;
    }

    public int getQuantity() {
        return quantity;
    }

    public int getImageRes() {
        return imageRes;
    }

    // ===== SETTER =====
    public void setQuantity(int quantity) {
        if (quantity < 1) {
            this.quantity = 1;
        } else {
            this.quantity = quantity;
        }
    }

    // ===== ACTION =====
    public void increase() {
        quantity++;
    }

    public void decrease() {
        if (quantity > 1) {
            quantity--;
        }
    }

    // ===== TOTAL =====
    public int getTotalPrice() {
        return price * quantity;
    }
}
