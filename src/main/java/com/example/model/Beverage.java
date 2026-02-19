package com.example.model;

public class Beverage {

    private String name;
    private double price;

    public Beverage(String name, double price) {
        this.name = name;
        this.price = price;
    }

    @Override
    public String toString() {
        return "Beverage{name='" + name + "', price=" + price + "}";
    }
}
