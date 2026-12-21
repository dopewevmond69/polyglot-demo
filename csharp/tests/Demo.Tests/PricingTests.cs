using Demo;
using Xunit;

namespace Demo.Tests;

public class PricingTests
{
    [Fact]
    public void TakesThePercentageOff()
    {
        Assert.Equal(150m, Pricing.ApplyDiscount(200m, 25m));
    }
}
