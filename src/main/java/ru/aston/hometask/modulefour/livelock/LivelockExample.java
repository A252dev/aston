package ru.aston.hometask.modulefour.livelock;

public class LivelockExample {

    private static boolean firstReady = true;
    private static boolean secondReady = true;

    public static void main(String[] args) {

        Thread thread1 = new Thread(() -> {
            while (firstReady) {
                if (secondReady) {
                    System.out.println("Поток 1: уступаю дорогу потоку 2");
                    Thread.yield();
                }
            }

            System.out.println("Поток 1 завершил работу");
        });

        Thread thread2 = new Thread(() -> {
            while (secondReady) {
                if (firstReady) {
                    System.out.println("Поток 2: уступаю дорогу потоку 1");
                    Thread.yield();
                }
            }

            System.out.println("Поток 2 завершил работу");
        });

        thread1.start();
        thread2.start();
    }
}
