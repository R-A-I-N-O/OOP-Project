package payment;
import exception.PaymentFailedException;

public class CreditCardPayment implements Payable, Refundable {
    private final String cardNumber;
    public CreditCardPayment(String cardNumber) {
        this.cardNumber = cardNumber;
    }

    @Override
    public boolean pay(double amount) throws PaymentFailedException {

        if (amount <= 0) {
            throw new PaymentFailedException("Invalid payment amount");
        }

        System.out.println("Paid " + amount + " using Credit Card");
        return true;
    }

    @Override
    public void refund(double amount) {

        if (amount <= 0) {
            System.out.println("Invalid refund amount");
            return;
        }

        System.out.println("Refunded " + amount + " to Credit Card");
    }

}
