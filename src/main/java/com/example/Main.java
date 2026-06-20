package com.example;

public class Main {
    public static void main(String[] args) {
        System.out.println("Hello world!");

        try {
            int num = 5 / 0;
        }
        catch(Exception e)
        {

            System.out.println("Exception caught: " + e.getMessage());
            e.printStackTrace();

        }

    }
}