package org.example.service;

import org.example.model.Room;
import java.util.*;


public class RoomCollectionManager {
    private final List<Room> rooms = new ArrayList<>();
    private final Map<Integer, Room> roomsByNumber = new HashMap<>();
    private final Set<Integer> uniqueRoomNumbers = new HashSet<>();

    public void replaceAll(Collection<Room> source) {
        rooms.clear();
        roomsByNumber.clear();
        uniqueRoomNumbers.clear();

        for (Room room : source) {
            if (uniqueRoomNumbers.add(room.getRoomNumber())) {
                rooms.add(room);
                roomsByNumber.put(room.getRoomNumber(), room);
            }
        }
    }

    public List<Room> getAll() {
        return Collections.unmodifiableList(rooms);
    }

    public Room findByNumber(int roomNumber) {
        return roomsByNumber.get(roomNumber);
    }

    public boolean containsRoomNumber(int roomNumber) {
        return uniqueRoomNumbers.contains(roomNumber);
    }
}
