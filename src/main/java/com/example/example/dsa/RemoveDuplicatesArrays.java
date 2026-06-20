package com.example.example.dsa;

import java.util.Arrays;

public class RemoveDuplicatesArrays {

    public static void main(String args[])
    {
        int arr[]={1,2,2,3,4,4,5,6};
        Arrays.sort(arr);

        int j=0;
        int i;
        for(i=0;i<arr.length-1;i++)
        {
            if(arr[i]!=arr[i+1])
                arr[j++]=arr[i];
        }
        arr[j]=arr[i++];
        for(int k=0;k<=j;k++)
            System.out.print(arr[k]);
    }

}
