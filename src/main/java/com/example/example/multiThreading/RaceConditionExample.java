package com.example.example.multiThreading;

import java.util.concurrent.atomic.AtomicInteger;

class Counter {
//    int count = 0;
    AtomicInteger count=new AtomicInteger(0);

    void increment() {
//        count++; // Not atomic
        count.incrementAndGet();
    }

    //Solution 1 to avoid race condition
//    synchronized void increment() {
//        count++; // Not atomic
//    }
}
//Occurs when multiple threads access a shared resource and
// try to change it simultaneously, leading to unpredictable results.
/*✅ 3. Key Methods of AtomicInteger
Method	Description
get()	Returns current value
set(int newValue)	Sets a new value
getAndIncrement()	Returns current value, then increments
incrementAndGet()	Increments first, then returns new value
getAndDecrement()	Returns current value, then decrements
decrementAndGet()	Decrements first, then returns new value
addAndGet(int delta)	Adds delta atomically
compareAndSet(int expect, int update)	Updates value only if current value equals expect (CAS operation)*/
public class RaceConditionExample {
    public static void main(String[] args) throws InterruptedException {
        Counter counter = new Counter();

        Thread t1 = new Thread(() -> {
            for (int i = 0; i < 1000; i++) counter.increment();
        });
        Thread t2 = new Thread(() -> {
            for (int i = 0; i < 1000; i++) counter.increment();
        });

        Thread t3=new Thread(()->{
            for(int k=0;k<1000;k++) counter.increment();
        });

        t1.start();
        t2.start();
        t3.start();

        //You're telling the main thread:
        //“Wait here until t1, t2, and t3 finish executing.”
        //without join output will be 0
        t1.join();
        t2.join();
        t3.join();

        //without synchronosed or atmoicinteger op will not be 3000 beacuse
        // at the same time 3 threads can increemnt
        // and return the same value instead of getting it incremented twice
        System.out.println("Count: " + counter.count); // Likely < 2000 due to race condition
    }
}


/*
Thread t1 = new Thread(task);
Thread t2 = new Thread(task);

t1.start();
t2.start();

t1.join();
t2.join();

System.out.println(count.get()); // 2000 ✅ safe
        Without AtomicInteger, using int could give wrong results due to race conditions.
*/
