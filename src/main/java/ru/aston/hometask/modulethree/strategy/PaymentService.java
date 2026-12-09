package ru.aston.hometask.modulethree.strategy;

import java.util.Objects;

public class PaymentService {

    private PaymentStrategy paymentStrategy;

    public PaymentService(final PaymentStrategy paymentStrategy) {
        this.paymentStrategy = Objects.requireNonNull(
                paymentStrategy,
                "Payment strategy cannot be null"
        );
    }

    public void setPaymentStrategy(final PaymentStrategy paymentStrategy) {
        this.paymentStrategy = Objects.requireNonNull(
                paymentStrategy,
                "Payment strategy cannot be null"
        );
    }

    public void pay(final double amount) {
        paymentStrategy.pay(amount);
    }
}
