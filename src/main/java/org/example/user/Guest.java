package user;




import java.util.List;
import java.util.ArrayList;
import booking.Booking;

public class Guest extends User {
    private final List<Booking> bookings = new ArrayList<>();

    public Guest(String fullName, String login, String password) {
        super(fullName, login, password);
    }

    @Override
    public String getRole() {
        return "Guest";
    }

    public List<Booking> getBookings() {
        return bookings;
    }

    public void addBooking(Booking booking) {
        bookings.add(booking);
    }
}
