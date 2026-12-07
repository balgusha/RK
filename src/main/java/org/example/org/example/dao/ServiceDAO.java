package org.example.dao;

import org.example.database.DatabaseConnection;
import org.example.service.Service;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ServiceDAO {
    public void addService(String serviceName, double price) throws SQLException {
        String sql = "INSERT INTO services (service_name, price) VALUES (?, ?)";
        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, serviceName);
            ps.setDouble(2, price);
            ps.executeUpdate();
            System.out.println("Service added.");
        }
    }

    public List<Service> getAllServices() throws SQLException {
        List<Service> services = new ArrayList<>();
        String sql = "SELECT service_id, service_name, price FROM services ORDER BY service_id";
        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                services.add(new Service(rs.getInt("service_id"), rs.getString("service_name"),
                        rs.getDouble("price")));
            }
        }
        return services;
    }

    public void updateServicePrice(int serviceId, double price) throws SQLException {
        String sql = "UPDATE services SET price = ? WHERE service_id = ?";
        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setDouble(1, price);
            ps.setInt(2, serviceId);
            System.out.println("Updated services: " + ps.executeUpdate());
        }
    }

    public void deleteService(int serviceId) throws SQLException {
        String sql = "DELETE FROM services WHERE service_id = ?";
        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, serviceId);
            System.out.println("Deleted services: " + ps.executeUpdate());
        }
    }
}
