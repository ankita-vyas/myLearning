package com.example.example.dsa;

public class LargestElementInArray {

    public static void main(String args[])
    {
        int num[]={1,4,5,7,8,9,3};
        int larg=num[0];
        for(int i=0;i<num.length;i++)
        {
            if(num[i]>larg)
                larg=num[i];
        }
        System.out.println(larg);
    }
}
