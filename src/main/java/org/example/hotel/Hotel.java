package hotel;


import java.util.List;
import java.util.ArrayList;
import user.CustomException;

public class Hotel {
    private final String name;
    private final String city;
    private final List<Room> rooms = new ArrayList<>();

    public Hotel(String name, String city) {
        this.name = name;
        this.city = city;
    }

    public String getName() {
        return name;
    }

    public String getCity() {
        return city;
    }

    public void addRoom(Room room) {
        rooms.add(room);
    }

    public List<Room> getRooms() {
        return rooms;
    }

    public void showRooms() {
        System.out.println("Қонақүй: " + name + " | Қала: " + city);
        System.out.println("Бөлмелер тізімі:");
        for (Room room : rooms) {
            room.showInfo();
        }
    }

    public Room findRoom(int number) throws CustomException {
        for (Room room : rooms) {
            if (room.getNumber() == number) {
                return room;
            }
        }
        throw new CustomException("Мұндай бөлме табылмады.");
    }
}
