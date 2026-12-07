package payment;


import user.CustomException;

public class Payment {
    private static int nextId = 1;
    private final int id;
    private final int bookingId;
    private final double amount;
    private final String method;
    private final String status;

    public Payment(int bookingId, double amount, String method) {
        this.id = nextId++;
        this.bookingId = bookingId;
        this.amount = amount;
        this.method = method;
        this.status = "Төленді";
    }

    public int getBookingId() {
        return bookingId;
    }

    public void showInfo() {
        System.out.println("Төлем №" + id + " | Бронь №" + bookingId);
        System.out.println("Сома: " + amount + " тг");
        System.out.println("Төлем түрі: " + method);
        System.out.println("Статус: " + status);
    }
}
