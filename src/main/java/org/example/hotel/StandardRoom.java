package hotel;


import user.CustomException;

public class StandardRoom extends Room {
    public StandardRoom(int number, double pricePerNight) {
        super(number, pricePerNight);
    }

    @Override
    public String getRoomType() {
        return "Standard";
    }
}
