package com.example.example.dsa;

public class EquilibriumIndex {

    public static void main(String args[])
    {
        int arr[]=  {2,3,-1,8,4};//{1, 2, 3} ;//{-7, 1, 5, 2, -4, 3, 0};
        int i,ls=0,rs=0,ts=0;
        int index=-1;

        for(int j=0;j<arr.length;j++)
            ts=ts+arr[j];

        for(i=0;i<arr.length;i++)
        {
            rs=ts-ls-arr[i];
            if(ls==rs)
            {
                index=i ;
            }
            ls=ls+arr[i];
        }
        System.out.println(index);
    }
}
