package com.example.demo

object Pricing {
  def applyDiscount(price: Double, percent: Double): Double = price - price * percent / 100
}
