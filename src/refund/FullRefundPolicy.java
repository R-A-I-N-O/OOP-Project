package discount;

public class FullRefundPolicy implements RefundPolicy {

    public double calculateRefund(double amountPaid) {
        return amountPaid;
    }
}
