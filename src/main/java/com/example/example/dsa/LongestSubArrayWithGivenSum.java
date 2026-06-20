package com.example.example.dsa;

import java.util.HashMap;
import java.util.Map;

public class LongestSubArrayWithGivenSum {

    public static void main(String args[])
    {
        int array[] = {1,2,3,5,1,9};
        int k=10;
        int sum=0;
        int maxLength=0;
        Map<Integer,Integer> map=new HashMap<>();

        for(int i=0;i<array.length;i++)  //1,3,6,11,12,21   //9,7,4,-1,-2,-11
        {
            sum=sum+array[i];
            if(sum==k)
                maxLength=i+1;
            else
            {
                int temp=sum-k;
                if(map.containsKey(temp))
                {
                   maxLength=Math.max(i-map.get(temp),maxLength);
                }
                map.put(sum,i);
            }
        }
                System.out.println(maxLength);


//        for(int i=0;i<array.length;i++)
//        {
//            sum=sum+array[i];
//            if(sum==k)
//            {
//                maxLength=Math.max(maxLength,i+1);
//            }
//            else{
//                int temp= sum-k;
//                if(map.containsKey(temp)){
//                    maxLength=Math.max(maxLength,i-map.get((temp)));
//                }
//                map.put(sum,i);
//            }
//
//
//        }
//        System.out.println(maxLength);
    }
}
