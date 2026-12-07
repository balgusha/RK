package booking;


import hotel.*;
import payment.*;
import user.*;

public class BookingDetails {
    private final int nights;
    private final String checkInDate;

    public BookingDetails(int nights, String checkInDate) {
        this.nights = nights;
        this.checkInDate = checkInDate;
    }

    public int getNights() {
        return nights;
    }

    public String getCheckInDate() {
        return checkInDate;
    }
}
