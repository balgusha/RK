package payment;


import user.CustomException;

public abstract class PaymentMethod {
    public abstract String pay(double amount) throws CustomException;
}
