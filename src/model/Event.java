package model;

public abstract class Event {
    private final String eventCode;
    private final String title;
    private final double basePrice;

    public Event(String eventCode, String title, double basePrice) {
        this.eventCode = eventCode;
        this.title = title;
        this.basePrice = basePrice;
    }

    public String getEventCode() {
        return eventCode;
    }

    public String getTitle() {
        return title;
    }

    public double getBasePrice() {
        return basePrice;
    }

    public abstract double calculateTicketPrice();
}
