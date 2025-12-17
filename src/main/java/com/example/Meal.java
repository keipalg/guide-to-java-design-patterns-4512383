package com.example;

public abstract class Meal {

    private int price;

    public Meal(int price) {
        this.price = price;
    }

    public int getPrice() {
        return price;
    }

    public void setPrice(int price) {
        this.price = price;
    }

    // Add clone method
    public abstract Meal clone();
}
