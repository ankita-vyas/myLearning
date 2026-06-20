package com.example.example.multiThreading;

public class PrintOddAndEven {
    private static final Object lock = new Object();
    private static int number = 1;
    private static final int MAX = 10;

        public static void main(String args[])
        {

            Thread odd=new Thread(()->{
                synchronized (lock) {
                    while(number<10) {
                        if(number%2!=0) {
                            System.out.println(number);
                            number++;
                            lock.notify();
                        }
                        else
                        {
                            try {
                                lock.wait();
                            } catch (InterruptedException e) {
                                throw new RuntimeException(e);
                            }
                        }

                    }
                }

            });

            Thread even=new Thread(()->
            {
                synchronized (lock) {

                    while(number<10) {
                        if(number%2==0) {
                            System.out.println(number);
                            number++;
                            lock.notify();
                        }
                        else
                        {
                            try {
                                lock.wait();
                            } catch (InterruptedException e) {
                                throw new RuntimeException(e);
                            }
                        }

                    }
                }
            });
            odd.start();
            even.start();
        }
}
