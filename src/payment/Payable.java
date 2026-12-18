package payment;

import exception.PaymentFailedException;

public interface Payable {

    boolean pay(double amount);

}
