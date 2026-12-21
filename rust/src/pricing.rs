pub fn apply_discount(price: f64, percent: f64) -> f64 {
    price - price * percent / 100.0
}
