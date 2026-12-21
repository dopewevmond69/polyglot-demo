package com.example.demo;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PricingTest {
    @Test
    void takesThePercentageOff() {
        assertEquals(150.0, Pricing.applyDiscount(200, 25));
    }
}
