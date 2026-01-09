package com.example.coffeekita;

public class CoffeeModel {

    int image;
    String name, desc, price, category;

    public CoffeeModel(int image, String name, String desc, String price, String category) {
        this.image = image;
        this.name = name;
        this.desc = desc;
        this.price = price;
        this.category = category;
    }

    public int getImage() {
        return image;
    }

    public String getName() {
        return name;
    }

    public String getDesc() {
        return desc;
    }

    public String getPrice() {
        return price;
    }

    public String getCategory() {
        return category;
    }
}
