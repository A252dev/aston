package ru.aston.hometask.modulethree.strategy;

public class SbpPayment implements PaymentStrategy {

    @Override
    public void pay(double amount) {
        System.out.println("Оплата через СПБ: " + amount);
    }
}
