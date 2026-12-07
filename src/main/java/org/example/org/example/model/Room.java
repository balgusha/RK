package org.example.model;

public class Room {
    private final int roomId;
    private final int roomNumber;
    private final String typeName;
    private final String statusName;
    private final double pricePerNight;

    public Room(int roomId, int roomNumber, String typeName, String statusName, double pricePerNight) {
        this.roomId = roomId;
        this.roomNumber = roomNumber;
        this.typeName = typeName;
        this.statusName = statusName;
        this.pricePerNight = pricePerNight;
    }

    public int getRoomId() { return roomId; }
    public int getRoomNumber() { return roomNumber; }
    public String getTypeName() { return typeName; }
    public String getStatusName() { return statusName; }
    public double getPricePerNight() { return pricePerNight; }

    @Override
    public String toString() {
        return "ID: " + roomId + " | Room: " + roomNumber + " | Type: " + typeName
                + " | Status: " + statusName + " | Price/night: " + pricePerNight;
    }
}
