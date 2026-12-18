package payment;

public interface Payable {

    void pay(double amount) throws PaymentFailedException;

}
