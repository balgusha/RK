package org.example.service;

public class CashPaymentStrategy implements PaymentStrategy {
    @Override
    public String getMethodName() {
        return "Cash";
    }
}
