namespace Demo;

public static class Pricing
{
    public static decimal ApplyDiscount(decimal price, decimal percent) => price - price * percent / 100;
}
