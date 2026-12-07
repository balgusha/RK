package user;




import java.util.List;
import java.util.ArrayList;
import booking.Booking;

public class AuthService {
    private final List<User> users = new ArrayList<>();

    public Guest register(String fullName, String login, String password) throws CustomException {
        if (fullName.isBlank() || login.isBlank() || password.isBlank()) {
            throw new CustomException("Барлық өрістерді толтырыңыз.");
        }
        if (password.length() < 4) {
            throw new CustomException("Құпиясөз кемінде 4 таңбадан тұруы керек.");
        }
        for (User user : users) {
            if (user.getLogin().equalsIgnoreCase(login)) {
                throw new CustomException("Бұл логин бұрын тіркелген.");
            }
        }
        Guest guest = new Guest(fullName, login, password);
        users.add(guest);
        return guest;
    }

    public User login(String login, String password) throws CustomException {
        for (User user : users) {
            if (user.getLogin().equals(login) && user.getPassword().equals(password)) {
                return user;
            }
        }
        throw new CustomException("Логин немесе құпиясөз қате.");
    }
}
