package com.example.example.dsa;

public class SecondLargestElement {
    public static void main(String args[])
    {
        int num[]={4,5,7,8,9,3,13};
        int larg=num[0];
        int secLarg=num[0];

        for(int i=0;i<num.length;i++)
        {
            if(num[i]>secLarg && num[i]<larg)
                secLarg=num[i];
        }
        System.out.println(secLarg);

        //another version to print both largest and second largest

        int newArr[]={88,5,2,8,9,0,4,23,64,89,12};

        int l=Integer.MIN_VALUE;
        int sl=Integer.MIN_VALUE;

        for(int i=0;i<newArr.length;i++)
        {
            if(newArr[i]>l)
            {
                sl=l;
                l=newArr[i];
            }
            else if(newArr[i] > sl && newArr[i] != l)   //to avoid duplicates
            {
               sl= newArr[i];
            }
        }
        System.out.println(l+ " "+sl);

    }
}
