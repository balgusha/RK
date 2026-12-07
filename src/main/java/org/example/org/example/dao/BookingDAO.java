package org.example.dao;

import org.example.database.DatabaseConnection;
import org.example.model.Booking;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class BookingDAO {
    public void addBooking(int guestId, int roomId, LocalDate checkIn,
                           LocalDate checkOut, double totalPrice) throws SQLException {
        String sql = "INSERT INTO bookings (guest_id, room_id, check_in, check_out, total_price) "
                + "VALUES (?, ?, ?, ?, ?)";
        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, guestId);
            ps.setInt(2, roomId);
            ps.setDate(3, Date.valueOf(checkIn));
            ps.setDate(4, Date.valueOf(checkOut));
            ps.setDouble(5, totalPrice);
            ps.executeUpdate();
            System.out.println("Booking added.");
        }
    }

    public List<Booking> getAllBookings() throws SQLException {
        List<Booking> bookings = new ArrayList<>();
        String sql = "SELECT booking_id, guest_name, room_number, check_in, "
                + "check_out, total_price FROM v_booking_details ORDER BY booking_id";
        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                bookings.add(new Booking(rs.getInt("booking_id"), rs.getString("guest_name"),
                        rs.getInt("room_number"), rs.getDate("check_in").toLocalDate(),
                        rs.getDate("check_out").toLocalDate(), rs.getDouble("total_price")));
            }
        }
        return bookings;
    }

    public void updateBookingPrice(int bookingId, double price) throws SQLException {
        String sql = "UPDATE bookings SET total_price = ? WHERE booking_id = ?";
        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setDouble(1, price);
            ps.setInt(2, bookingId);
            System.out.println("Updated bookings: " + ps.executeUpdate());
        }
    }

    public void deleteBooking(int bookingId) throws SQLException {
        String sql = "DELETE FROM bookings WHERE booking_id = ?";
        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, bookingId);
            System.out.println("Deleted bookings: " + ps.executeUpdate());
        }
    }
}
