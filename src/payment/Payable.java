package payment;

import exception.PaymentFailedException;

public interface Payable {

    void pay(double amount) throws PaymentFailedException;

}
