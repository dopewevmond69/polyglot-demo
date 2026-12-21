<?php

namespace Demo\Tests;

use Demo\Pricing;
use PHPUnit\Framework\TestCase;

final class PricingTest extends TestCase
{
    public function testTakesThePercentageOff(): void
    {
        $this->assertSame(150.0, Pricing::applyDiscount(200, 25));
    }
}
