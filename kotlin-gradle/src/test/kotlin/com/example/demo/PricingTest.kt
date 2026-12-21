package com.example.demo

import kotlin.test.Test
import kotlin.test.assertEquals

class PricingTest {
    @Test
    fun takesThePercentageOff() {
        assertEquals(150.0, applyDiscount(200.0, 25.0))
    }
}
