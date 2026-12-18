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
        EventCatalog catalog = new EventCatalog();
        catalog.addEvent(new Concert("C1", "Final is coming", 500, "AmrDiab", 100));
        Event concert = catalog.findByCode("C1");
        Customer customer = new Customer("Remon", "remon@gmail.com", "01234567890");

        System.out.println("Normal booking");
        BookingService service1 = new BookingService(new InMemoryBookingRepository(), new FullRefundPolicy(), new EmailNotification());
        CreditCardPayment card = new CreditCardPayment("9999999999999999");
        runBooking(service1, customer, concert, card, card);

        System.out.println();
        System.out.println("Swap test");
        BookingService service2 = new BookingService(new InMemoryBookingRepository(), new HalfRefundPolicy(), new SmsNotification());
        WalletPayment wallet = new WalletPayment(5000);
        runBooking(service2, customer, concert, wallet, wallet);

        System.out.println();
        System.out.println("Failed Payment");
        BookingService service3 = new BookingService(new InMemoryBookingRepository(), new FullRefundPolicy(), new EmailNotification());
        Booking booking = service3.createBooking(customer);
        service3.addItem(booking.getBookingId(), concert, 10);
        service3.applyDiscount(booking.getBookingId(), new PercentageDiscount(50));
        try {
            service3.checkout(booking.getBookingId(), new WalletPayment(100));
        } catch (PaymentFailedException e) {
            System.out.println("PaymentFailedException " + e.getMessage());
        }
        System.out.println("Booking Paid?" + booking.isPaid());
    }
        private static void runBooking(BookingService service,Customer customer,Event event,Payable payable,Refundable refundable){
            Booking booking = service.createBooking(customer);
            System.out.println("Created Booking "+booking.getBookingId());
            service.addItem(booking.getBookingId(), event,10);
            System.out.println("Ticket Price: "+event.calculateTicketPrice());
            System.out.println("Orignal Toyal: "+booking.getOriginalTotal());
            service.applyDiscount(booking.getBookingId(), new PercentageDiscount(50));
            System.out.println("after discount: "+ booking.calculateTotalAfterDiscount());
            service.checkout(booking.getBookingId(), payable);
            System.out.println("booking Paid ? " + booking.isPaid());
            service.cancel(booking.getBookingId(), refundable);
            System.out.println("booking Cancelled? " + booking.isCancelled());
            try {
                service.cancel(booking.getBookingId(), refundable);
            }catch (IllegalStateException e){
                System.out.println("IllegalStateException " + e.getMessage());
            }
        }


}
// Do what you can, with what you have, where you are

/* -----------------------------------------------------------------------------------
to git last update ---------> git pull origin main
to upload your code --------> git add .
                              git commit -m ("رسالة توضّح إيه اللي عدّلته")
                              git push
*/
