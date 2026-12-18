import discount.PercentageDiscount;
import exception.PaymentFailedException;
import model.Booking;
import model.Concert;
import model.Customer;
import model.Event;
import model.EventCatalog;
import notification.EmailNotification;
import notification.SmsNotification;
import payment.CreditCardPayment;
import payment.Payable;
import payment.Refundable;
import payment.WalletPayment;
import refund.FullRefundPolicy;
import refund.HalfRefundPolicy;
import repository.InMemoryBookingRepository;
import service.BookingService;

// Start before you feel ready
public class Main {
    public static void main(String[] args) {
        System.out.println("Hello world!");
    }
}
// Do what you can, with what you have, where you are

/* -----------------------------------------------------------------------------------
to git last update ---------> git pull origin main
to upload your code --------> git add .
                              git commit -m ("رسالة توضّح إيه اللي عدّلته")
                              git push
*/
