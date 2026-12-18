package model;

import java.util.ArrayList;
import discount.DiscountStrategy;
import discount.NoDiscount;

public class Booking {

    private final String bookingId;
    private final Customer customer;
    private final ArrayList<BookingItem> items;
    private DiscountStrategy discount;
    private boolean paid;
    private boolean cancelled;
    private double amountPaid;

    public Booking(String bookingId, Customer customer) {
        if (bookingId == null) {
            throw new IllegalArgumentException("Booking ID cannot be empty");
        }

        if (customer == null) {
            throw new IllegalArgumentException("Customer cannot be null");
        }

        this.bookingId = bookingId;
        this.customer = customer;
        this.items = new ArrayList<BookingItem>();
        this.discount = new NoDiscount();
        this.paid = false;
        this.cancelled = false;
        this.amountPaid = 0.0;
    }
    public void addItem(Event event, int quantity) {
        if (paid || cancelled) {
            throw new IllegalStateException("Cannot modify this booking");
        }

        items.add(new BookingItem(event, quantity));
    }
    public void setDiscount(DiscountStrategy discount) {
        if (paid || cancelled) {
            throw new IllegalStateException("Cannot change discount");
        }

        if (discount == null) {
            throw new IllegalArgumentException("Discount cannot be null");
        }

        this.discount = discount;
    }
    public double calculateOriginalTotal() {
        double total = 0.0;
        for (BookingItem item : items) {
            total += item.calculateSubtotal();
        }
        return total;
    }


    public double calculateTotalAfterDiscount() {
        return discount.apply(calculateOriginalTotal());
    }

    public void ensureCanBePaid() {
        if (paid)
            throw new IllegalStateException("Booking"+ bookingId+ "is already paid");
        if (cancelled)
            throw new IllegalStateException("Booking"+ bookingId+ " is cancelled");
        if (items.isEmpty())
            throw new IllegalStateException("Booking"+ bookingId+ " has no items");

    }
    public void ensureCanBeCancelled() {
        if (!paid)
            throw new IllegalStateException("Booking " + bookingId + " isn't paid");
        if(cancelled)
            throw new IllegalStateException("Booking "+ bookingId + " is already cancelled");
    }
    public void markPaid(double amount) {
        ensureCanBePaid();
        if (amount < 0) {
            throw new IllegalArgumentException("Amount cannot be negative");
        }
        this.paid = true;
        this.amountPaid = amount;
    }

    public void markCancelled() {
        ensureCanBeCancelled();
        this.cancelled = true;
    }
    public String getBookingId() {
        return bookingId;
    }

    public Customer getCustomer() {
        return customer;
    }

    public ArrayList<BookingItem> getItems() {
        return new ArrayList<BookingItem>(items);
    }

    public DiscountStrategy getDiscount() {
        return discount;
    }
    public boolean isPaid() {
        return paid;
    }

    public boolean isCancelled() {
        return cancelled;
    }

    public double getAmountPaid() {
        return amountPaid;
    }


}
