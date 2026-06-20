package com.example.example.clonemethod;

public class StringExample {


    public static void main(String arhs[])
    {

        final int arr[]=new int[]{1, 2, 3, 4};


        arr[2]=100;
        for(int num:arr)
        {
            System.out.println(num);
        }
        System.out.println();
        String s1="Ankita";
        s1="Rajesh";
        System.out.println(s1);


        String s = "Sachin";

        // concat() method appends
        // the string at the end
        s.concat(" Tendulkar");

        // This will print Sachin
        // because strings are
        // immutable objects
        System.out.println(s);
//        System.out.println(s3);
    }
}
