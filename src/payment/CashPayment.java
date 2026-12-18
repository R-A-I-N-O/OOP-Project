
package payment;

import exception.PaymentFailedException;

public class CashPayment implements Payable {

    @Override
    public void pay(double amount) throws PaymentFailedException {

        if (amount <= 0) {
            throw new PaymentFailedException("Invalid payment amount");
        }

        System.out.println("Paid " + amount + " using Cash");
    }

}
