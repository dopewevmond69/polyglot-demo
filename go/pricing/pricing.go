package pricing

func ApplyDiscount(price, percent float64) float64 {
	return price - price*percent/100
}
