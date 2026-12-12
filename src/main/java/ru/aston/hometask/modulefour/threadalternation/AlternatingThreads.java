package ru.aston.hometask.modulefour.threadalternation;

public class AlternatingThreads {

    private static final Object LOCK = new Object();
    private static boolean firstTurn = true;

    public static void main(String[] args) {

        Thread thread1 = new Thread(() -> {
            while (true) {
                synchronized (LOCK) {
                    while (!firstTurn) {
                        try {
                            LOCK.wait();
                        } catch (InterruptedException e) {
                            Thread.currentThread().interrupt();
                            return;
                        }
                    }

                    System.out.println("1");
                    firstTurn = false;
                    LOCK.notifyAll();
                }
            }
        });

        Thread thread2 = new Thread(() -> {
            while (true) {
                synchronized (LOCK) {
                    while (firstTurn) {
                        try {
                            LOCK.wait();
                        } catch (InterruptedException e) {
                            Thread.currentThread().interrupt();
                            return;
                        }
                    }

                    System.out.println("2");
                    firstTurn = true;
                    LOCK.notifyAll();
                }
            }
        });

        thread1.start();
        thread2.start();
    }
}
