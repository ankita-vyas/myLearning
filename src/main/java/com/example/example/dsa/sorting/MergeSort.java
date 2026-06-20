package com.example.example.dsa.sorting;

import java.util.ArrayList;
import java.util.List;

public class MergeSort {
    public static void main(String args[])
    {
        int arr[]={3,1,5,7,8,2};
        mergeSort(arr,0,arr.length-1);
        for(int num:arr)
        {
            System.out.println(num);
        }
    }

     static void mergeSort(int[] arr, int low, int high) {
        if(low>=high) return;

        int mid=(low+high)/2;
        mergeSort(arr,low,mid);
        mergeSort(arr,mid+1,high);
        merge(arr,low,mid,high);
    }

    private static void merge(int[] arr, int low, int mid, int high) {
        int left=low;
        int right=mid+1;
        List<Integer> lst=new ArrayList<>();
        while(left<=mid && right<=high)
        {
            if(arr[left]<=arr[right])
            {
                lst.add(arr[left]);
                left++;
            }
            else
            {
                lst.add(arr[right]);
                right++;
            }
        }
        while(left<=mid)
            lst.add(arr[left++]);
        while(right<=high)
            lst.add(arr[right++]);
        for (int i = low; i <= high; i++) {
            arr[i] = lst.get(i - low);
        }
//        System.out.println(lst);
    }


}
