module Pricing
  def self.apply_discount(price, percent)
    price - price * percent / 100.0
  end
end
