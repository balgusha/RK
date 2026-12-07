package app;


import booking.*;
import hotel.*;
import payment.*;
import user.*;

public class Main {
    public static void main(String[] args) {
        Hotel hotel = new Hotel("Smart Hotel", "Almaty");
        hotel.addRoom(new StandardRoom(101, 15000));
        hotel.addRoom(new StandardRoom(102, 15000));
        hotel.addRoom(new DeluxeRoom(201, 25000));
        hotel.addRoom(new DeluxeRoom(202, 25000));

        AuthService authService = new AuthService();
        BookingService bookingService = new BookingService(hotel);

        HotelMenu menu = new HotelMenu(
                authService,
                bookingService,
                hotel);
        menu.start();
    }
}
