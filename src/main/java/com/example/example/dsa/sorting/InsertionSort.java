package com.example.example.dsa.sorting;

public class InsertionSort {
    public static void main(String args[])
    {
        int arr[]={3,2,5,1,6,9};
        int j=0;
        for(int i=0;i<arr.length;i++)
        {
            j=i;
            while(j>0 && arr[j-1]>arr[j])
            {
                int temp=arr[j-1];
                arr[j-1]=arr[j];
                arr[j]=temp;
                j--;
            }
        }
        for(int num:arr)
            System.out.println(num);
    }
}
