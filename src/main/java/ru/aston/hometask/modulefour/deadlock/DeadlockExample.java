package ru.aston.hometask.modulefour.deadlock;

public class DeadlockExample {

    private static final Object RESOURCE_A = new Object();
    private static final Object RESOURCE_B = new Object();

    public static void main(String[] args) {

        Thread thread1 = new Thread(() -> {
            synchronized (RESOURCE_A) {
                System.out.println("Поток 1 захватил ресурс A");

                try {
                    Thread.sleep(100);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    return;
                }

                System.out.println("Поток 1 ожидает ресурс B");

                synchronized (RESOURCE_B) {
                    System.out.println("Поток 1 захватил ресурс B");
                }
            }
        });

        Thread thread2 = new Thread(() -> {
            synchronized (RESOURCE_B) {
                System.out.println("Поток 2 захватил ресурс B");

                try {
                    Thread.sleep(100);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    return;
                }

                System.out.println("Поток 2 ожидает ресурс A");

                synchronized (RESOURCE_A) {
                    System.out.println("Поток 2 захватил ресурс A");
                }
            }
        });

        thread1.start();
        thread2.start();
    }
}
