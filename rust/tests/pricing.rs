use demo::pricing::apply_discount;

#[test]
fn takes_the_percentage_off() {
    assert_eq!(apply_discount(200.0, 25.0), 150.0);
}
