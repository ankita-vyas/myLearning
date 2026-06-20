package com.example.example.dsa;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class MergeSortExample {

    public static void main(String[] args) {
        int arr[]={1,4,7,2,5,9,8};
        System.out.println(Arrays.toString(arr));
        mergesort(arr,0,arr.length-1);
        System.out.println(Arrays.toString(arr));
    }

    private static void mergesort(int[] arr, int low, int high) {
        if(low>=high)
            return;
        int m=(low+high)/2;
        mergesort(arr,low,m);
        mergesort(arr,m+1,high);
        merge(arr,low,m,high);
    }
    public static void merge(int arr[],int low,int mid,int high)
    {
        List<Integer> result=new ArrayList<>();
        int l=low,r=mid+1;
        while(l<=mid && r<=high)
        {
           if(arr[l]<arr[r]) {
               result.add(arr[l]);
               l++;
           }
           else {
               result.add(arr[r]);
               r++;
           }
        }
        while(l<=mid) {
            result.add(arr[l]);
            l++;
        }
        while(r<=high)
        {
            result.add(arr[r]);
            r++;
        }
        System.out.println(result); // ✅ copy back to array
        for (int i = low; i <= high; i++) {
            arr[i] = result.get(i - low);
        }
    }


}
