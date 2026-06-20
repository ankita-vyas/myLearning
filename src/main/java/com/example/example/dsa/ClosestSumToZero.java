package com.example.example.dsa;

import java.util.Arrays;

public class ClosestSumToZero {
    public static void main(String[] args) {
        int[] arr = {-8, 4, 5, -10, 3};  //-10,-8,3,4,5
        int result = closestSumToZero(arr);
        System.out.println("Max sum closest to zero: " + result);
    }
    public static int closestSumToZero(int[] arr) {

        Arrays.sort(arr);
        int minAbsVal=Integer.MAX_VALUE;
        int closetSum=Integer.MAX_VALUE;

        int l=0,r=arr.length-1;  //-10,-8,3,4,5
        while(l<r)
        {
            int sum=arr[l]+arr[r];                  //-5 ,-3,8
            if(Math.abs(sum)<Math.abs(minAbsVal))
            {
                minAbsVal=sum;             //5 ,3
               // closetSum=sum;                       //-5,-3

            }
            if(sum<0)
                l++;
            else r--;

        }
        return minAbsVal;
    }
}
