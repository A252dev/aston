package ru.aston.hometask.moduleone;

public class Main {

    public static void main(String[] args) {

        final MutableClass original = new MutableClass("Original");

        final ImmutableClass immutable = new ImmutableClass(original);

        System.out.println("Изначальное состояние:");
        System.out.println(immutable);

        original.setName("Changed original");

        System.out.println("\nПосле изменения исходного объекта:");
        System.out.println(immutable);

        final MutableClass copy = immutable.getMutableClass();

        copy.setName("Changed copy");

        System.out.println("\nПосле изменения объекта из геттера:");
        System.out.println(immutable);

        if (!"Original".equals(immutable.getMutableClass().getName())) {
            throw new AssertionError("ImmutableClass was modified!");
        }

        System.out.println("\nПроверка завершена!");
        System.out.println("ImmutableClass сохранил первоначальное состояние.");
    }
}
