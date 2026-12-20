import java.util.Scanner;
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
        Scanner input = new Scanner(System.in);
        EventCatalog catalog = new EventCatalog();
        catalog.addEvent(new Concert("C1", "Final is coming", 500, "AmrDiab", 100));
        catalog.addEvent(new Conference("CF1", "Women's Freedom", 20, 2, 50));
        catalog.addEvent(new SportsMatch("S1", "World Cup", 999999, "Span", "Egypt", 7000));

        System.out.println("For Demo Press 1\nFor Interactive Booking Press 2");
        int Choice = input.nextInt();
        input.nextLine();
        if (Choice == 2)
            runInteractive(input, catalog);
        else if (Choice == 1)
            runDemo(catalog);
        else {
            System.out.println("Invalid choice.");
            return;
        }
    }
    private static void printCatalog(EventCatalog catalog){
        System.out.println("\t\t\t\t\t CATALOG");
        for (Event i: catalog.getEvents()){
            System.out.println(i.getEventCode()+" - "+i.getTitle()+" - "+i.getClass().getSimpleName()+" - Ticket: "+i.calculateTicketPrice());
        }}

    private static void runInteractive(Scanner input,EventCatalog catalog){
        printCatalog(catalog);
        System.out.print("\nEvent code: ");
        Event event = catalog.findByCode(input.nextLine().toUpperCase());
        if (event == null)
        {
            System.out.println("Event not found.");
            return;
        }
        System.out.print("Name: ");
        String name = input.nextLine();
        System.out.print("Email: ");
        String email = input.nextLine();
        System.out.print("Phone: ");
        String phone = input.nextLine();
        Customer customer = new Customer(name, email, phone);
        System.out.print("How many tickets do u want: ");
        int quantity =input.nextInt();
        if (quantity <= 0){
            System.out.println("Invalid quantity.");
            return;
        }
        System.out.print("Discount % (0 for none): ");
        double discount = input.nextDouble();
        if (discount < 0 || discount > 100){
            System.out.println("Invalid discount.");
            return;
        }
        System.out.print("Choose Payment Method \n(1): Credit Card \n(2): Wallet: \n");
        int paymentChoice = input.nextInt();
        input.nextLine();

        BookingService service;
        Payable payable;
        Refundable refundable;

        if (paymentChoice ==2){
            System.out.print("Wallet Balance: ");
            double balance =input.nextDouble();
            input.nextLine();
            WalletPayment wallet= new WalletPayment(balance);
            payable = wallet;
            refundable= wallet;
            service=    new BookingService(new InMemoryBookingRepository(),new HalfRefundPolicy(),new SmsNotification());

        }
        else if (paymentChoice == 1) {
            System.out.print("Card number (16 digits): ");
            String cardNumber = input.nextLine();
            CreditCardPayment card = new CreditCardPayment(cardNumber);
            payable = card;
            refundable = card;
            service = new BookingService(new InMemoryBookingRepository(), new FullRefundPolicy(), new EmailNotification());
        }
        else {
            System.out.println("Invalid choice.");
            return;
        }
        Booking booking = service.createBooking(customer);
        service.addItem(booking.getBookingId(), event,quantity);
        if (discount>0)
            service.applyDiscount(booking.getBookingId(), new PercentageDiscount(discount));

        System.out.println("Created Booking "+booking.getBookingId()+
                "\nTicket Price: "+event.calculateTicketPrice()+
                "\nOrignal Toyal: "+booking.getOriginalTotal()+
                "\nafter discount: "+booking.calculateTotalAfterDiscount());
        System.out.println("Do you want to Pay "+booking.calculateTotalAfterDiscount()+" y/n");
        String approve= input.nextLine();
        if (approve.equals("n")){
            System.out.println("Payment Failed duo to customer Bakhieel!!! \nHe can't afford even a ticket!");
            return;
        }
        else
        {
        try {
            service.checkout(booking.getBookingId(), payable);
            System.out.println("booking Paid ? "+booking.isPaid());
        }catch (PaymentFailedException e){
            System.out.println("Payment Failed Exception "+e.getMessage());
            System.out.println("Booking Paid?"+booking.isPaid());
            return;
        }}
        System.out.print("Do you want to Cancel ur booking? y/n: ");
        String cancel= input.nextLine();
        if (cancel.equals("y")){
            service.cancel(booking.getBookingId(), refundable);
            System.out.println("booking Cancelled? "+booking.isCancelled());
        }
    }

    private static void runDemo(EventCatalog catalog){
        printCatalog(catalog);
        Event concert = catalog.findByCode("C1");
        Event conference =catalog.findByCode("CF1");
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
        runBooking(service2, customer, conference, wallet, wallet);

        System.out.println();
        System.out.println("\t\t\t\t\t FAILED PAYMENT");
        BookingService service3 = new BookingService(new InMemoryBookingRepository(), new FullRefundPolicy(), new EmailNotification());
        Booking booking = service3.createBooking(customer);
        service3.addItem(booking.getBookingId(), sportsMatch, 10);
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
            System.out.println("Illegal State Exception " + e.getMessage());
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
