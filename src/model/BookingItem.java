package model;

public class BookingItem {

    private Event event;
    private int quantity;

    public BookingItem(Event event, int quantity) {
        setEvent(event);
        setQuantity(quantity);
    }

    public Event getEvent() {
        return event;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setEvent(Event event) {
        if (event == null) {
            throw new IllegalArgumentException("Event cannot be null");
        }
        this.event = event;
    }

    public void setQuantity(int quantity) {
        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be greater than zero");
        }
        this.quantity = quantity;
    }

    public double calculateSubtotal() {
        return event.calculateTicketPrice() * quantity;
    }
}
