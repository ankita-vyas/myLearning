package com.example.example.dsa.sorting;

public class SelectionSort {

    public static void main(String args[])
    {
        int arr[]={3,5,1,7,0,2,4};

        for(int i=0;i<arr.length;i++)
        {
            int min=i;
            for(int j=i+1;j<arr.length;j++)
            {
                if(arr[min]>arr[j])
                    min=j;
            }
            int temp=arr[min];
            arr[min]=arr[i];
            arr[i]=temp;
        }
        for(int num:arr)
            System.out.println(num);
    }
}
