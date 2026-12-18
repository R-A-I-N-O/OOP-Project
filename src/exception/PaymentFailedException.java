package exception;

public class PaymentFailedException extends RuntimeException {
    public PaymentFailedException(String invalidPaymentAmount) {
    }
}
