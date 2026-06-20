package com.example.example.multiThreading;
//This is a deadlock — the program does not terminate, and no more output is printed.
public class DeadlockExample {

    // Two shared locks (resources)
    private static final Object lock1 = new Object();
    private static final Object lock2 = new Object();

    public static void main(String[] args) throws InterruptedException {

        // Thread 1: locks lock1, then tries to lock lock2
        Thread t1 = new Thread(() -> {
            synchronized (lock1) {
                System.out.println("Thread 1: Locked lock1");

                try { Thread.sleep(100); } catch (InterruptedException ignored) {}

                synchronized (lock2) {
                    System.out.println("Thread 1: Locked lock2");
                }
            }
        });

        // Thread 2: locks lock2, then tries to lock lock1
        Thread t2 = new Thread(() -> {
            synchronized (lock2) {
                System.out.println("Thread 2: Locked lock2");

                try { Thread.sleep(100); } catch (InterruptedException ignored) {}

                synchronized (lock1) {
                    System.out.println("Thread 2: Locked lock1");
                }
            }
        });

//        Thread 1 locks lock1, then waits for lock2.
//
//                Thread 2 locks lock2, then waits for lock1.
//
//                Deadlock occurs.
        t1.start();
        t2.start();
//        t1.join();
//        t2.join();

    }

    //solution
    //✅ 1. Consistent Lock Ordering
//    Thread t1 = new Thread(() -> {
//        synchronized (lock1) {
//            System.out.println("Thread 1: Locked lock1");
//            try { Thread.sleep(100); } catch (InterruptedException e) {}
//            synchronized (lock2) {
//                System.out.println("Thread 1: Locked lock2");
//            }
//        }
//    });
//
//    Thread t2 = new Thread(() -> {
//        synchronized (lock1) {
//            System.out.println("Thread 2: Locked lock1");
//            try { Thread.sleep(100); } catch (InterruptedException e) {}
//            synchronized (lock2) {
//                System.out.println("Thread 2: Locked lock2");
//            }
//        }
//    });
//Try-Lock with Timeout (ReentrantLock)
//📌 Concept:
//Use ReentrantLock.tryLock() which attempts to acquire a lock within a timeout,
// so threads don't wait forever.
//
//✅ Fix using ReentrantLock:

//import java.util.concurrent.locks.ReentrantLock;
//import java.util.concurrent.TimeUnit;
//
//ReentrantLock lock1 = new ReentrantLock();
//ReentrantLock lock2 = new ReentrantLock();
//
//Thread t1 = new Thread(() -> {
//    try {
//        if (lock1.tryLock(1, TimeUnit.SECONDS)) {
//            System.out.println("Thread 1: locked lock1");
//            try {
//                Thread.sleep(100);
//                if (lock2.tryLock(1, TimeUnit.SECONDS)) {
//                    try {
//                        System.out.println("Thread 1: locked lock2");
//                    } finally {
//                        lock2.unlock();
//                    }
//                } else {
//                    System.out.println("Thread 1: couldn't acquire lock2");
//                }
//            } finally {
//                lock1.unlock();
//            }
//        }
//    } catch (InterruptedException e) {}
//});
//And similarly for t2.
//
//✅ Result:
//No deadlock — if a lock isn't acquired in time, the thread backs off.
}