package com.example.example.multiThreading;



public class ThreadJConsoleDemo {

    public static void main(String[] args) {
        // Start multiple threads
        for (int i = 1; i <= 5; i++) {
            Thread t = new Thread(new MyTask(), "Worker-" + i);
            t.start();
        }

        // Keep the main thread running
        while (true) {
            try {
                Thread.sleep(5000); // prevent program from exiting
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}

class MyTask implements Runnable {
    @Override
    public void run() {
        while (true) {
            // Simulate CPU load
            double x = Math.random() * Math.random();
            try {
                Thread.sleep(1000); // simulate work
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}
