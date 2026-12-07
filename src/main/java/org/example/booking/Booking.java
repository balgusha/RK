package booking;


import hotel.*;
import payment.*;
import user.*;

public class Booking {
    private static int nextId = 1;
    private final int id;
    private final Guest guest;
    private final Room room;
    private final BookingDetails details;
    private String status;

    public Booking(Guest guest, Room room, BookingDetails details) {
        this.id = nextId++;
        this.guest = guest;
        this.room = room;
        this.details = details;
        this.status = "Күтуде";
    }

    public int getId() {
        return id;
    }

    public Guest getGuest() {
        return guest;
    }

    public Room getRoom() {
        return room;
    }

    public BookingDetails getDetails() {
        return details;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public double getTotalPrice() {
        return room.getPricePerNight() * details.getNights();
    }

    public void showInfo() {
        System.out.println("Бронь №" + id);
        System.out.println("Қонақ: " + guest.getFullName());
        System.out.println("Бөлме: " + room.getNumber() + " (" + room.getRoomType() + ")");
        System.out.println("Кіру күні: " + details.getCheckInDate());
        System.out.println("Түн саны: " + details.getNights());
        System.out.println("Жалпы баға: " + getTotalPrice() + " тг");
        System.out.println("Статус: " + status);
        System.out.println("");
    }
}
