package com.example.demo

import org.scalatest.funsuite.AnyFunSuite

class PricingTest extends AnyFunSuite {
  test("takes the percentage off") {
    assert(Pricing.applyDiscount(200, 25) == 150.0)
  }
}
