package ru.aston.hometask.modulethree.decorator;

import java.util.Objects;

public abstract class CoffeeDecorator implements Coffee {

    protected final Coffee coffee;

    protected CoffeeDecorator(final Coffee coffee) {
        this.coffee = Objects.requireNonNull(
                coffee,
                "Coffee cannot be null"
        );
    }
}
