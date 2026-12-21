<?php

namespace Demo;

final class Pricing
{
    public static function applyDiscount(float $price, float $percent): float
    {
        return $price - $price * $percent / 100;
    }
}
