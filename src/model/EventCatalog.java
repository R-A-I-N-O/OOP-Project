package model;

import java.util.ArrayList;

public class EventCatalog {
    private ArrayList<Event> events;

    public EventCatalog() {
        this.events = new ArrayList<Event>();
    }

    public void addEvent(Event event) {
        if (event == null) {
            throw new IllegalArgumentException("Event cannot be null.");
        }
        events.add(event);
    }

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

    public ArrayList<Event> getEvents() {
        return events;
    }
}
