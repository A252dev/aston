package ru.aston.hometask.modulethree.strategy;

public class CashPayment implements PaymentStrategy {

    @Override
    public void pay(double amount) {
        System.out.println("Оплата наличными: " + amount);
    }
}
