package repository;

import java.util.ArrayList;
import java.util.List;
import exception.BookingNotFoundException;
import model.Booking;

public class InMemoryBookingRepository implements BookingRepository {

    private final ArrayList<Booking> bookings;

    public InMemoryBookingRepository() {
        this.bookings = new ArrayList<>();
    }

    @Override
    public void save(Booking booking) {
        if (booking == null) {
            throw new IllegalArgumentException("Booking cannot be null");
        }

        for (int i = 0; i < bookings.size(); i++) {
            Booking current = bookings.get(i);
            if (current != null
                    && current.getBookingId() != null
                    && current.getBookingId().equals(booking.getBookingId())) {
                bookings.set(i, booking);
                return;
            }
        }

        bookings.add(booking);
    }

    @Override
    public Booking findById(String id) {
        if (id == null || id.trim().isEmpty()) {
            throw new IllegalArgumentException("Booking ID cannot be empty");
        }

        for (int i = 0; i < bookings.size(); i++) {
            Booking current = bookings.get(i);
            if (current != null && id.equals(current.getBookingId())) {
                return current;
            }
        }

        throw new BookingNotFoundException("Booking not found: " + id);
    }

    @Override
    public List<Booking> findAll() {
        return new ArrayList<>(bookings);
    }
}
