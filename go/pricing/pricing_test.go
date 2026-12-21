package pricing

import "testing"

func TestApplyDiscountTakesThePercentageOff(t *testing.T) {
	if got := ApplyDiscount(200, 25); got != 150 {
		t.Fatalf("got %v, want 150", got)
	}
}
