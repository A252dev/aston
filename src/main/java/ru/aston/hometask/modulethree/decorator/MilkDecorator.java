package ru.aston.hometask.modulethree.decorator;

public class MilkDecorator extends CoffeeDecorator {

    public MilkDecorator(final Coffee coffee) {
        super(coffee);
    }

    @Override
    public String getDescription() {
        return coffee.getDescription() + ", молоко";
    }

    @Override
    public double getCost() {
        return coffee.getCost() + 30;
    }
}
