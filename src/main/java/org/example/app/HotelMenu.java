package app;


import java.util.Scanner;
import booking.*;
import hotel.*;
import payment.*;
import user.*;

public class HotelMenu {
    private final Scanner scanner = new Scanner(System.in);
    private final AuthService authService;
    private final BookingService bookingService;
    private final Hotel hotel;

    public HotelMenu(AuthService authService, BookingService bookingService, Hotel hotel) {
        this.authService = authService;
        this.bookingService = bookingService;
        this.hotel = hotel;
    }

    public void start() {
        System.out.println("");
        System.out.println("ҚОНАҚҮЙДІ БРОНДАУ ЖҮЙЕСІ");
        System.out.println("");

        while (true) {
            System.out.println("1. Тіркелу");
            System.out.println("2. Жүйеге кіру");
            System.out.println("3. Бағдарламадан шығу");
            System.out.print("Таңдау: ");
            String choice = scanner.nextLine();

            if (choice.equals("1")) {
                register();
            } else if (choice.equals("2")) {
                login();
            } else if (choice.equals("3")) {
                System.out.println("Жүйеден шықтыңыз.");
                break;
            } else {
                System.out.println("Қате таңдау. Қайта енгізіңіз.");
            }
        }
    }

    private void register() {
        try {
            System.out.print("Аты-жөніңіз: ");
            String name = scanner.nextLine();
            System.out.print("Логин: ");
            String login = scanner.nextLine();
            System.out.print("Құпиясөз: ");
            String password = scanner.nextLine();

            Guest guest = authService.register(name, login, password);
            System.out.println("Тіркелу сәтті аяқталды. Қош келдіңіз, " + guest.getFullName() + "!");
        } catch (CustomException e) {
            System.out.println("Қате: " + e.getMessage());
        }
    }

    private void login() {
        try {
            System.out.print("Логин: ");
            String login = scanner.nextLine();
            System.out.print("Құпиясөз: ");
            String password = scanner.nextLine();

            User user = authService.login(login, password);
            System.out.println("Жүйеге сәтті кірдіңіз: " + user.getFullName());
            System.out.println("Пайдаланушы рөлі: " + user.getRole());

            if (user instanceof Guest) {
                guestMenu((Guest) user);
            }
        } catch (CustomException e) {
            System.out.println("Кіру қатесі: " + e.getMessage());
        }
    }

    private void guestMenu(Guest guest) {
        while (true) {
            System.out.println();
            System.out.println("ҚОНАҚ МӘЗІРІ");
            System.out.println("1. Бөлмелерді көру");
            System.out.println("2. Бөлмені брондау");
            System.out.println("3. Бронь үшін төлеу");
            System.out.println("4. Броньнан бас тарту");
            System.out.println("5. Менің броньдарым және төлемдерім");
            System.out.println("6. Профильді көру");
            System.out.println("7. Шығу");
            System.out.print("Таңдау: ");
            String choice = scanner.nextLine();

            try {
                if (choice.equals("1")) {
                    hotel.showRooms();
                } else if (choice.equals("2")) {
                    createBooking(guest);
                } else if (choice.equals("3")) {
                    payBooking(guest);
                } else if (choice.equals("4")) {
                    cancelBooking(guest);
                } else if (choice.equals("5")) {
                    bookingService.showHistory(guest);
                } else if (choice.equals("6")) {
                    showProfile(guest);
                } else if (choice.equals("7")) {
                    System.out.println("Профильден шықтыңыз.");
                    break;
                } else {
                    System.out.println("Қате таңдау. Қайта енгізіңіз.");
                }
            } catch (CustomException e) {
                System.out.println("Қате: " + e.getMessage());
            }
        }
    }

    private void createBooking(Guest guest) throws CustomException {
        hotel.showRooms();
        System.out.print("Бөлме нөмірі: ");
        int roomNumber = readInt();
        System.out.print("Қанша түн: ");
        int nights = readInt();
        System.out.print("Кіру күні (мысалы, 2026-10-20): ");
        String date = scanner.nextLine();

        Booking booking = bookingService.createBooking(guest, roomNumber, nights, date);
        System.out.println("Бронь сәтті жасалды. Бронь нөмірі: " + booking.getId());
        System.out.println("Жалпы төлем: " + booking.getTotalPrice() + " тг");
    }

    private void payBooking(Guest guest) throws CustomException {
        System.out.print("Бронь нөмірі: ");
        int bookingId = readInt();
        System.out.println("1. Банк картасы");
        System.out.println("2. Қолма-қол ақша");
        System.out.print("Төлем түрі: ");
        String choice = scanner.nextLine();

        PaymentMethod method;
        if (choice.equals("1")) {
            method = new CardPayment();
        } else if (choice.equals("2")) {
            method = new CashPayment();
        } else {
            throw new CustomException("Төлем түрі дұрыс таңдалмады.");
        }
        bookingService.makePayment(guest, bookingId, method);
    }

    private void cancelBooking(Guest guest) throws CustomException {
        System.out.print("Бронь нөмірі: ");
        int bookingId = readInt();
        bookingService.cancelBooking(guest, bookingId);
    }

    private void showProfile(Guest guest) {
        System.out.println("Аты-жөні: " + guest.getFullName());
        System.out.println("Логин: " + guest.getLogin());
        System.out.println("Рөлі: " + guest.getRole());
    }

    private int readInt() throws CustomException {
        String value = scanner.nextLine();
        try {
            return Integer.parseInt(value);
        } catch (NumberFormatException e) {
            throw new CustomException("Сан енгізу керек.");
        }
    }
}
