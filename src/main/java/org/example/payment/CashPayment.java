package payment;


import user.CustomException;

public class CashPayment extends PaymentMethod {
    @Override
    public String pay(double amount) throws CustomException {
        if (amount <= 0) {
            throw new CustomException("Төлем сомасы дұрыс емес.");
        }
        return "Қолма-қол төлем сәтті қабылданды: " + amount + " тг";
    }
}
