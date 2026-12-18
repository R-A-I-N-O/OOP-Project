package discount;

public class HalfRefundPolicy implements RefundPolicy {

    public double calculateRefund(double amountPaid) {
        return amountPaid * 0.5;
    }
}
