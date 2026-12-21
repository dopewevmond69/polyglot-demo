require "pricing"

RSpec.describe Pricing do
  it "takes the percentage off" do
    expect(Pricing.apply_discount(200, 25)).to eq(150)
  end
end
