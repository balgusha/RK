package org.example.service;

public class CardPaymentStrategy implements PaymentStrategy {
    @Override
    public String getMethodName() {
        return "Card";
    }
}
