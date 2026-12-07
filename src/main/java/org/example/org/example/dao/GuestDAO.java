package org.example.dao;

import org.example.database.DatabaseConnection;
import org.example.model.Guest;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class GuestDAO {
    public void addGuest(String fullName, String phone, String email) throws SQLException {
        String sql = "INSERT INTO guests (full_name, phone, email) VALUES (?, ?, ?)";
        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, fullName);
            ps.setString(2, phone);
            ps.setString(3, email.isBlank() ? null : email);
            ps.executeUpdate();
            System.out.println("Guest added.");
        }
    }

    public List<Guest> getAllGuests() throws SQLException {
        List<Guest> guests = new ArrayList<>();
        String sql = "SELECT guest_id, full_name, phone, email FROM guests ORDER BY guest_id";
        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                guests.add(new Guest(rs.getInt("guest_id"), rs.getString("full_name"),
                        rs.getString("phone"), rs.getString("email")));
            }
        }
        return guests;
    }

    public void updateGuestPhone(int guestId, String phone) throws SQLException {
        String sql = "UPDATE guests SET phone = ? WHERE guest_id = ?";
        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, phone);
            ps.setInt(2, guestId);
            System.out.println("Updated guests: " + ps.executeUpdate());
        }
    }

    public void deleteGuest(int guestId) throws SQLException {
        String sql = "DELETE FROM guests WHERE guest_id = ?";
        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, guestId);
            System.out.println("Deleted guests: " + ps.executeUpdate());
        }
    }
}
