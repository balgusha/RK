package org.example.model;

import java.time.LocalDate;

public class Booking {
    private final int bookingId;
    private final String guestName;
    private final int roomNumber;
    private final LocalDate checkIn;
    private final LocalDate checkOut;
    private final double totalPrice;

    public Booking(int bookingId, String guestName, int roomNumber,
                   LocalDate checkIn, LocalDate checkOut, double totalPrice) {
        this.bookingId = bookingId;
        this.guestName = guestName;
        this.roomNumber = roomNumber;
        this.checkIn = checkIn;
        this.checkOut = checkOut;
        this.totalPrice = totalPrice;
    }

    public int getBookingId() { return bookingId; }
    public String getGuestName() { return guestName; }
    public int getRoomNumber() { return roomNumber; }
    public LocalDate getCheckIn() { return checkIn; }
    public LocalDate getCheckOut() { return checkOut; }
    public double getTotalPrice() { return totalPrice; }

    @Override
    public String toString() {
        return "ID: " + bookingId + " | Guest: " + guestName + " | Room: " + roomNumber
                + " | Check-in: " + checkIn + " | Check-out: " + checkOut
                + " | Total: " + totalPrice;
    }
}
