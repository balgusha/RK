package org.example.database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class DatabaseConnection {
    private static final String URL = "jdbc:postgresql://localhost:5432/hotel_db";
    private static final String USER = "postgres";
    private static final String PASSWORD = "0202";

    private static String env(String name, String fallback) {
        String value = System.getenv(name);
        return value == null || value.isBlank() ? fallback : value;
    }

    public static Connection getConnection() throws SQLException {
        if (PASSWORD == null || PASSWORD.isBlank()) {
            throw new SQLException("Set the HOTEL_DB_PASSWORD environment variable before starting the application.");
        }
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    // Қосымша Employees және Payments бөлімдеріне арналған кестелер.
    public static void initializeExtraTables() throws SQLException {
        String employees = "CREATE TABLE IF NOT EXISTS employees (" +
                "employee_id SERIAL PRIMARY KEY, full_name VARCHAR(120) NOT NULL, " +
                "position VARCHAR(80) NOT NULL, phone VARCHAR(30), salary NUMERIC(12,2) DEFAULT 0)";
        String payments = "CREATE TABLE IF NOT EXISTS payments (" +
                "payment_id SERIAL PRIMARY KEY, booking_id INTEGER REFERENCES bookings(booking_id) ON DELETE SET NULL, amount NUMERIC(12,2) NOT NULL, " +
                "payment_method VARCHAR(40) NOT NULL, payment_date DATE NOT NULL DEFAULT CURRENT_DATE)";
        try (Connection con = getConnection(); Statement st = con.createStatement()) {
            st.execute(employees);
            st.execute(payments);
        }
    }
}
