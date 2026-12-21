package com.example.demo;

public final class Pricing {
    private Pricing() {}

    public static double applyDiscount(double price, double percent) {
        return price - price * percent / 100;
    }
}
