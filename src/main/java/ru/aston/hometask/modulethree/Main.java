package ru.aston.hometask.modulethree;

import ru.aston.hometask.modulethree.adapter.AdvancedAudioPlayer;
import ru.aston.hometask.modulethree.adapter.AudioPlayer;
import ru.aston.hometask.modulethree.adapter.AudioPlayerAdapter;
import ru.aston.hometask.modulethree.builder.Computer;
import ru.aston.hometask.modulethree.builder.ComputerBuilder;
import ru.aston.hometask.modulethree.chain.AuthenticationHandler;
import ru.aston.hometask.modulethree.chain.AuthorizationHandler;
import ru.aston.hometask.modulethree.chain.ContentHandler;
import ru.aston.hometask.modulethree.decorator.Coffee;
import ru.aston.hometask.modulethree.decorator.MilkDecorator;
import ru.aston.hometask.modulethree.decorator.SimpleCoffee;
import ru.aston.hometask.modulethree.decorator.SugarDecorator;
import ru.aston.hometask.modulethree.proxy.Image;
import ru.aston.hometask.modulethree.proxy.ImageProxy;
import ru.aston.hometask.modulethree.strategy.CardPayment;
import ru.aston.hometask.modulethree.strategy.CashPayment;
import ru.aston.hometask.modulethree.strategy.PaymentService;
import ru.aston.hometask.modulethree.strategy.SbpPayment;

public class Main {

    public static void main(String[] args) {

        demonstrateStrategy();
        demonstrateChain();
        demonstrateBuilder();
        demonstrateProxy();
        demonstrateDecorator();
        demonstrateAdapter();
    }

    private static void demonstrateStrategy() {

        System.out.println("\n===== STRATEGY =====");

        PaymentService paymentService =
                new PaymentService(new CardPayment());

        paymentService.pay(1000);

        paymentService.setPaymentStrategy(new CashPayment());
        paymentService.pay(500);

        paymentService.setPaymentStrategy(new SbpPayment());
        paymentService.pay(1500);
    }

    private static void demonstrateChain() {

        System.out.println("\n===== CHAIN OF RESPONSIBILITY =====");

        AuthenticationHandler authentication =
                new AuthenticationHandler();
        AuthorizationHandler authorization =
                new AuthorizationHandler();
        ContentHandler content =
                new ContentHandler();

        authentication.setNext(authorization).setNext(content);

        System.out.println("\nПервый запрос:");
        authentication.handle("authorized admin");

        System.out.println("\nВторой запрос:");
        authentication.handle("authorized user");

        System.out.println("\nТретий запрос:");
        authentication.handle("user");
    }

    private static void demonstrateBuilder() {

        System.out.println("\n===== BUILDER =====");

        Computer computer = new ComputerBuilder()
                .processor("Intel Core i7")
                .ram(32)
                .storage(1000)
                .graphicsCard("NVIDIA RTX 4070")
                .build();

        Computer officeComputer = new ComputerBuilder()
                .processor("Intel Core i5")
                .ram(16)
                .storage(512)
                .build();

        Computer gamingComputer = new ComputerBuilder()
                .processor("AMD Ryzen 7")
                .ram(32)
                .storage(2000)
                .graphicsCard("NVIDIA RTX 4080")
                .build();

        System.out.println(computer);
        System.out.println(officeComputer);
        System.out.println(gamingComputer);
    }

    private static void demonstrateProxy() {

        System.out.println("\n===== PROXY =====");

        Image image = new ImageProxy("photo.jpg");

        System.out.println("Изображение создано.");

        System.out.println("\nПервый вызов:");
        image.display();

        System.out.println("\nВторой вызов:");
        image.display();
    }

    private static void demonstrateDecorator() {

        System.out.println("\n===== DECORATOR =====");

        Coffee coffee = new SimpleCoffee();

        System.out.println(coffee.getDescription());
        System.out.println("Стоимость: " + coffee.getCost());

        Coffee coffeeWithMilk = new MilkDecorator(coffee);

        System.out.println("\n" + coffeeWithMilk.getDescription());
        System.out.println("Стоимость: " + coffeeWithMilk.getCost());

        Coffee coffeeWithMilkAndSugar =
                new SugarDecorator(coffeeWithMilk);

        System.out.println("\n" + coffeeWithMilkAndSugar.getDescription());
        System.out.println("Стоимость: " + coffeeWithMilkAndSugar.getCost());
    }

    private static void demonstrateAdapter() {

        System.out.println("\n===== ADAPTER =====");

        AudioPlayer player = new AudioPlayerAdapter(
                new AdvancedAudioPlayer()
        );

        player.play("movie.mp4");
    }
}
