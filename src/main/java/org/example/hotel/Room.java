package hotel;


import user.CustomException;

public abstract class Room {
    private final int number;
    private final double pricePerNight;
    private boolean available;

    public Room(int number, double pricePerNight) {
        this.number = number;
        this.pricePerNight = pricePerNight;
        this.available = true;
    }

    public int getNumber() {
        return number;
    }

    public double getPricePerNight() {
        return pricePerNight;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    public abstract String getRoomType();

    public void showInfo() {
        System.out.println("Бөлме: " + number);
        System.out.println("Түрі: " + getRoomType());
        System.out.println("Бір түн бағасы: " + pricePerNight + " тг");
        System.out.println("Күйі: " + (available ? "Бос" : "Брондалған"));
        System.out.println("----------------------------");
    }
}
