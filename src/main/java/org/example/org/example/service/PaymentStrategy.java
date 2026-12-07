package org.example.service;

/** Strategy interface: each payment type supplies its own method name. */
public interface PaymentStrategy {
    String getMethodName();
}
