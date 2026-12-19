import discount.*;
import exception.*;
import model.*;
import notification.*;
import payment.*;
import refund.*;
import repository.*;
import service.*;

// Start before you feel ready

public class Main {
    public static void main(String[] args) {
        EventCatalog catalog = new EventCatalog();
        catalog.addEvent(new Concert("C1", "Final is coming", 500, "AmrDiab", 100));
        catalog.addEvent(new Conference("CF1","Women's Freedom",20,2,50));
        catalog.addEvent(new SportsMatch("S1","World Cup",999999,"Span","Egypt",7000));

        System.out.println("\t\t\t\t\t CATALOG");
        for (Event i: catalog.getEvents()){
            System.out.println(i.getEventCode()+" - "+i.getTitle()+" | "+i.getClass().getSimpleName()+" |Ticket: "+i.calculateTicketPrice());
        }

        Event concert = catalog.findByCode("C1");
        Event Cconference =catalog.findByCode("CF1");
        Event sportsMatch = catalog.findByCode("S1");
        Customer customer = new Customer("Remon", "remon@gmail.com", "01234567890");



        System.out.println("\t\t\t\t\t NORMAL BOOKING");
        BookingService service1 = new BookingService(new InMemoryBookingRepository(), new FullRefundPolicy(), new EmailNotification());
        CreditCardPayment card = new CreditCardPayment("9999999999999999");
        runBooking(service1, customer, concert, card, card);

        System.out.println();
        System.out.println("\t\t\t\t\t SWAP TEST");
        BookingService service2 = new BookingService(new InMemoryBookingRepository(), new HalfRefundPolicy(), new SmsNotification());
        WalletPayment wallet = new WalletPayment(5000);
        runBooking(service2, customer, concert, wallet, wallet);

        System.out.println();
        System.out.println("\t\t\t\t\t FAILED PAYMENT");
        BookingService service3 = new BookingService(new InMemoryBookingRepository(), new FullRefundPolicy(), new EmailNotification());
        Booking booking = service3.createBooking(customer);
        service3.addItem(booking.getBookingId(), concert, 10);
        service3.applyDiscount(booking.getBookingId(), new PercentageDiscount(50));
        try {
            service3.checkout(booking.getBookingId(), new WalletPayment(100));
        } catch (PaymentFailedException e) {
            System.out.println("Payment Failed Exception " + e.getMessage());
        }
        System.out.println("Booking Paid?" + booking.isPaid());
    }

        private static Booking prepareBooking(BookingService service,Customer customer,Event event){
            Booking booking = service.createBooking(customer);
            service.addItem(booking.getBookingId(), event,10);
            service.applyDiscount(booking.getBookingId(), new PercentageDiscount(50));
            return booking;
        }
        private static void runBooking(BookingService service,Customer customer,Event event,Payable payable,Refundable refundable){
            Booking booking = prepareBooking(service,customer, event);
            System.out.println("Created Booking "+booking.getBookingId()+
                    "\nTicket Price: "+event.calculateTicketPrice()+
                    "\nOrignal Toyal: "+booking.getOriginalTotal()+
                    "\nafter discount: "+ booking.calculateTotalAfterDiscount());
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
