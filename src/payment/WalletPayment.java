package payment;
import exception.PaymentFailedException;

public class WalletPayment implements Payable, Refundable {

    private double balance;

    public WalletPayment(double balance) {
        this.balance = balance;
    }

    @Override
    public void pay(double amount) throws PaymentFailedException {

        if (amount <= 0) {
            throw new PaymentFailedException("Invalid payment amount");
        }

        if (amount > balance) {
            throw new PaymentFailedException("Not enough wallet balance");
        }

        balance = balance - amount;

        System.out.println("Paid " + amount + " using Wallet");
        System.out.println("Remaining Balance: " + balance);
    }

    @Override
    public void refund(double amount) {

        if (amount <= 0) {
            System.out.println("Invalid refund amount");
            return;
        }

        balance = balance + amount;

        System.out.println("Refunded " + amount + " to Wallet");
        System.out.println("New Balance: " + balance);
    }

    public double getBalance() {
        return balance;
    }

}
