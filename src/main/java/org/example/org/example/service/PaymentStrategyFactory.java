package org.example.service;

/** Factory selects the payment strategy requested by the user. */
public class PaymentStrategyFactory {
    private PaymentStrategyFactory() { }

    public static PaymentStrategy create(String method) {
        if (method == null) {
            throw new IllegalArgumentException("Payment method is required");
        }
        return switch (method.trim().toLowerCase()) {
            case "cash", "қолма-қол", "наличные" -> new CashPaymentStrategy();
            case "card", "банк картасы", "карта" -> new CardPaymentStrategy();
            default -> throw new IllegalArgumentException(
                    "Unknown payment method. Use Cash or Card.");
        };
    }
}
