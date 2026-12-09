package ru.aston.hometask.modulethree.strategy;

public class CardPayment implements PaymentStrategy {

    @Override
    public void pay(double amount) {
        System.out.println("Оплата банковской картой: " + amount);
    }
}
