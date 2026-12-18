package model;

import java.util.ArrayList;

// الكلاس ده بيلم كل الإيفنتات في قايمة واحدة عشان نضيف وندور فيها بسهولة
public class EventCatalog {
    // قايمة شايلة كل الإيفنتات
    private ArrayList<Event> events;

    // بنجهز قايمة فاضية أول ما نعمل أوبجيكت من الكلاس
    public EventCatalog() {
        this.events = new ArrayList<Event>();
    }

    // إضافة إيفنت جديد مع التأكد إنه مش null
    public void addEvent(Event event) {
        if (event == null) {
            throw new IllegalArgumentException("Event cannot be null.");
        }
        events.add(event);
    }

    // بندور على إيفنت بالكود بتاعه، ولو مش موجود نرجع null
    public Event findByCode(String eventCode) {
        if (eventCode == null) {
            return null;
        }
        for (int i = 0; i < events.size(); i++) {
            Event e = events.get(i);
            if (eventCode.equals(e.getEventCode())) {
                return e;
            }
        }
        return null;
    }

    // رجّع قايمة الإيفنتات كلها
    public ArrayList<Event> getEvents() {
        return events;
    }
}
