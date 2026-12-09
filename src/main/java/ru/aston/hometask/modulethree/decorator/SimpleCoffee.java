package ru.aston.hometask.modulethree.decorator;

public class SimpleCoffee implements Coffee {

    @Override
    public String getDescription() {
        return "Обычный кофе";
    }

    @Override
    public double getCost() {
        return 100;
    }
}
