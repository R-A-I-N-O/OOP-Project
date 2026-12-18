package discount;

public class NoDiscount implements DiscountStrategy {

    public double apply(double originalTotal) {
        return originalTotal;
    }
}
