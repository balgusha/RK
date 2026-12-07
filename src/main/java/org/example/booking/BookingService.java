package booking;


import java.util.List;
import java.util.ArrayList;
import hotel.*;
import payment.*;
import user.*;

public class BookingService {
    private final Hotel hotel;
    private final List<Booking> bookings = new ArrayList<>();
    private final List<Payment> payments = new ArrayList<>();

    public BookingService(Hotel hotel) {
        this.hotel = hotel;
    }

    public Booking createBooking(Guest guest, int roomNumber, int nights, String checkInDate)
            throws CustomException {
        if (nights <= 0) {
            throw new CustomException("Түн саны 1 немесе одан көп болуы керек.");
        }
        if (checkInDate.isBlank()) {
            throw new CustomException("Кіру күнін енгізіңіз.");
        }
        Room room = hotel.findRoom(roomNumber);
        if (!room.isAvailable()) {
            throw new CustomException("Бұл бөлме бос емес.");
        }
        BookingDetails details = new BookingDetails(nights, checkInDate);
        Booking booking = new Booking(guest, room, details);
        room.setAvailable(false);
        bookings.add(booking);
        guest.addBooking(booking);
        return booking;
    }

    public void makePayment(Guest guest, int bookingId, PaymentMethod method) throws CustomException {
        Booking booking = findBooking(guest, bookingId);
        if (booking.getStatus().equals("Бас тартылды")) {
            throw new CustomException("Бас тартылған бронь үшін төлем жасауға болмайды.");
        }
        if (booking.getStatus().equals("Төленді")) {
            throw new CustomException("Бұл бронь үшін төлем жасалған.");
        }
        String result = method.pay(booking.getTotalPrice());
        Payment payment = new Payment(booking.getId(), booking.getTotalPrice(),
                method.getClass().getSimpleName());
        payments.add(payment);
        booking.setStatus("Төленді");
        System.out.println(result);
    }

    public void cancelBooking(Guest guest, int bookingId) throws CustomException {
        Booking booking = findBooking(guest, bookingId);
        if (booking.getStatus().equals("Бас тартылды")) {
            throw new CustomException("Бұл бронь бұрын бас тартылған.");
        }
        booking.setStatus("Бас тартылды");
        booking.getRoom().setAvailable(true);
        System.out.println("Броньнан бас тартылды.");
    }

    public void showHistory(Guest guest) {
        boolean found = false;
        for (Booking booking : bookings) {
            if (booking.getGuest().equals(guest)) {
                booking.showInfo();
                found = true;
            }
        }
        if (!found) {
            System.out.println("Сізде әзірге бронь жоқ.");
        }
        System.out.println("Төлемдер тарихы:");
        boolean paymentFound = false;
        for (Payment payment : payments) {
            for (Booking booking : guest.getBookings()) {
                if (payment.getBookingId() == booking.getId()) {
                    payment.showInfo();
                    paymentFound = true;
                }
            }
        }
        if (!paymentFound) {
            System.out.println("Төлемдер жоқ.");
        }
    }

    private Booking findBooking(Guest guest, int bookingId) throws CustomException {
        for (Booking booking : bookings) {
            if (booking.getId() == bookingId && booking.getGuest().equals(guest)) {
                return booking;
            }
        }
        throw new CustomException("Бұл бронь табылмады немесе сізге тиесілі емес.");
    }
}
