package com.example.example.dsa;

public class  SortWithRecurrsion {

    public static void main(String args[])
    {
        int num=8;
        int times=num;
        int result=square(num,times);
        System.out.println(result);

    }

    static int square(int n,int times)
    {
        if(times==0)
            return 0;

        return n+square(n,times-1);
    }
}
