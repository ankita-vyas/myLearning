package com.example.example.dsa.sorting;

public class BubbleSort {

    public static void main(String args[])
    {
        int arr[]={1,8,0,3,4,5};

        for(int i=0;i<arr.length;i++)
        {

            for(int j=0;j<arr.length-i-1;j++)
            {
                if(arr[j]>arr[j+1])
                {
                    int temp=arr[j];
                    arr[j]=arr[j+1];
                    arr[j+1]=temp;

                }
            }
        }
        for(int num:arr)
            System.out.println(num);
    }
}
