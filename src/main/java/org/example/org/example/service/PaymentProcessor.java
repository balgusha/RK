package org.example.service;

/**
 * High-level payment component. It works with the PaymentStrategy abstraction,
 * not with CashPaymentStrategy or CardPaymentStrategy directly.
 */
public class PaymentProcessor {
    private final PaymentStrategy strategy;

    public PaymentProcessor(PaymentStrategy strategy) {
        if (strategy == null) {
            throw new IllegalArgumentException("Payment strategy cannot be null");
        }
        this.strategy = strategy;
    }

    public String getPaymentMethod() {
        return strategy.getMethodName();
    }
}
