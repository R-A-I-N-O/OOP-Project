package discount;

public class FixedAmountDiscount implements DiscountStrategy {

    private double amount;

    public FixedAmountDiscount(double amount) {
        this.amount = amount;
    }

    public double apply(double originalTotal) {
        return Math.max(0, originalTotal - amount);
    }
}
