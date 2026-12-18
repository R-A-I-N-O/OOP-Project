package discount;

public class PercentageDiscount implements DiscountStrategy {

    private double percentage;

    public PercentageDiscount(double percentage) {
        this.percentage = percentage;
    }

    public double apply(double originalTotal) {
        return originalTotal - (originalTotal * percentage / 100);
    }
}
