package payment;


import user.CustomException;

public class CardPayment extends PaymentMethod {
    @Override
    public String pay(double amount) throws CustomException {
        if (amount <= 0) {
            throw new CustomException("Төлем сомасы дұрыс емес.");
        }
        return "Картамен төлем сәтті өтті: " + amount + " тг";
    }
}
