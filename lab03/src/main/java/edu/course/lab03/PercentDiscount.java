package edu.course.lab03;

public class PercentDiscount implements DiscountPolicy {

    private final double percent;

    public PercentDiscount(double percent) {
        if (percent < 0 || percent > 100) {
            throw new IllegalArgumentException(
                    "Percent must be in range [0, 100], got: " + percent);
        }
        this.percent = percent;
    }

    @Override
    public double apply(double price) {
        if (price < 0) {
            throw new IllegalArgumentException("Price must be non-negative, got: " + price);
        }
        return price * (1 - percent / 100.0);
    }
}