package ru.aston.hometask.modulethree;

import ru.aston.hometask.modulethree.strategy.CardPayment;
import ru.aston.hometask.modulethree.strategy.CashPayment;
import ru.aston.hometask.modulethree.strategy.PaymentService;
import ru.aston.hometask.modulethree.strategy.SbpPayment;

public class Main {

    public static void main(String[] args) {

        PaymentService paymentService =
                new PaymentService(new CardPayment());

        paymentService.pay(1000);

        paymentService.setPaymentStrategy(new CashPayment());
        paymentService.pay(500);

        paymentService.setPaymentStrategy(new SbpPayment());
        paymentService.pay(1500);
    }
}
