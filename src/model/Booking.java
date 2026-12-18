package model;

import java.util.ArrayList;
import discount.DiscountStrategy;
import discount.NoDiscount;

public class Booking {

    private String bookingId;
    private Customer customer;
    private ArrayList<BookingItem> items;
    private DiscountStrategy discount;
    private boolean paid;
    private boolean cancelled;
    private double amountPaid;

    public Booking(String bookingId, Customer customer) {
        if (bookingId == null || bookingId.trim().isEmpty()) {
            throw new IllegalArgumentException("Booking ID cannot be empty");
        }

        if (customer == null) {
            throw new IllegalArgumentException("Customer cannot be null");
        }

        this.customer = customer;
        this.bookingId = bookingId;
        this.items = new ArrayList<BookingItem>();
        this.discount = new NoDiscount();
        this.paid = false;
        this.cancelled = false;
        this.amountPaid = 0.0;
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

    public void addItem(Event event, int quantity) {
        if (paid || cancelled) {
            throw new IllegalStateException("Cannot modify this booking");
        }

        BookingItem item = new BookingItem(event, quantity);
        items.add(item);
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
        for (int i = 0; i < items.size(); i++) {
            total += items.get(i).calculateSubtotal();
        }
        return total;
    }

    public double calculateTotalAfterDiscount() {
        double originalTotal = calculateOriginalTotal();
        return discount.apply(originalTotal);
    }

    public void markPaid(double amount) {
        if (paid) {
            throw new IllegalStateException("Booking is already paid");
        }

        if (cancelled) {
            throw new IllegalStateException("Booking is cancelled");
        }

        if (amount < 0) {
            throw new IllegalArgumentException("Amount cannot be negative");
        }

        if (items.isEmpty()) {
            throw new IllegalStateException("Booking has no items");
        }

        this.amountPaid = amount;
        this.paid = true;
    }

    public void markCancelled() {
        if (!paid) {
            throw new IllegalStateException("Cannot cancel an unpaid booking");
        }

        if (cancelled) {
            throw new IllegalStateException("Booking is already cancelled");
        }

        this.cancelled = true;
    }
}
