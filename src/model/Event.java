package model;

// كلاس الإيفنت الأساسي اللي شايل الحاجات المشتركة
public abstract class Event {
    private final String eventCode;
    private final String title;
    private final double basePrice;

    // بنستلم بيانات الإيفنت الأساسية وقت الإنشاء
    public Event(String eventCode, String title, double basePrice) {
        this.eventCode = eventCode;
        this.title = title;
        this.basePrice = basePrice;
    }

    public String getEventCode() { return eventCode; }
    public String getTitle() { return title; }
    public double getBasePrice() { return basePrice; }
    // كل نوع إيفنت هيحدد حساب تذكرته بطريقته
    public abstract double calculateTicketPrice();
}
