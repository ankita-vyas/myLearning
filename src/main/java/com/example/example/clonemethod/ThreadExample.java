package com.example.example.clonemethod;

class MyThread extends Thread {
    @Override
    public void run() {
        synchronized (this) {
            for (int i = 0; i < 5; i++) {
                System.out.println(i);
                try {
                    Thread.sleep(1000); // Simulate work with a sleep
                } catch (InterruptedException e) {
                    System.out.println(e);
                }
            }
        }
    }
}

public class ThreadExample {
    public static void main(String[] args) {
        MyThread thread1 = new MyThread();
        MyThread thread2 = new MyThread();

        thread1.start();
        thread2.start();

        try {
            thread1.join();  // Main thread waits for thread1 to finish
            thread2.join();  // Main thread waits for thread2 to finish
        } catch (InterruptedException e) {
            System.out.println(e);
        }

        System.out.println("Both threads have finished.");
    }
}
