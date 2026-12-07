
package org.example.dao;

import org.example.database.DatabaseConnection;
import org.example.model.Room;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.LinkedHashMap;
import java.util.Map;

public class RoomDAO {

    // Добавление комнаты
    public void addRoom(int roomNumber, int typeId, int statusId)
            throws SQLException {

        String sql = "INSERT INTO rooms (room_number, type_id, status_id) VALUES (?, ?, ?)";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, roomNumber);
            ps.setInt(2, typeId);
            ps.setInt(3, statusId);

            ps.executeUpdate();
        }
    }

    // Получение всех комнат
    public List<Room> getAllRooms() throws SQLException {

        List<Room> rooms = new ArrayList<>();

        String sql = "SELECT room_id, room_number, type_name, status_name, price_per_night "
                + "FROM v_room_details ORDER BY room_id";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                rooms.add(new Room(
                        rs.getInt("room_id"),
                        rs.getInt("room_number"),
                        rs.getString("type_name"),
                        rs.getString("status_name"),
                        rs.getDouble("price_per_night")
                ));
            }
        }

        return rooms;
    }

    // Получение всех статусов с их ID
    public Map<Integer, String> getAllStatuses() throws SQLException {

        Map<Integer, String> statuses = new LinkedHashMap<>();

        String sql = "SELECT status_id, status_name FROM room_status ORDER BY status_id";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                statuses.put(
                        rs.getInt("status_id"),
                        rs.getString("status_name")
                );
            }
        }

        return statuses;
    }

    // Изменение статуса комнаты
    public void updateRoomStatus(int roomId, int statusId)
            throws SQLException {

        String sql = "UPDATE rooms SET status_id = ? WHERE room_id = ?";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, statusId);
            ps.setInt(2, roomId);
            ps.executeUpdate();
        }
    }

    // Удаление комнаты
    public void deleteRoom(int roomId) throws SQLException {

        String sql = "DELETE FROM rooms WHERE room_id = ?";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, roomId);
            ps.executeUpdate();
        }
    }
}
