
package payment;

import exception.PaymentFailedException;

public class CashPayment implements Payable {

    @Override
    public boolean pay(double amount){
        System.out.println("Cash received: "+amount);
        return true;
    }

}
