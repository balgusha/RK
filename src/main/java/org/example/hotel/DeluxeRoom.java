package hotel;


import user.CustomException;

public class DeluxeRoom extends Room {
    public DeluxeRoom(int number, double pricePerNight) {
        super(number, pricePerNight);
    }

    @Override
    public String getRoomType() {
        return "Deluxe";
    }
}
