package com.example.example.dsa;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class LeadersInArray {

    public static void main(String args[])
    {
        int nums[]={1, 2, 5, 3, 1, 2};
        List<Integer> list=new ArrayList<>();
       /* int j=0;
        for(int i=0;i<=nums.length-1;i++)
        {
            for( j=i+1;j<=nums.length-1;j++)
            {
                if(nums[i]>nums[j])
                    continue;
                else break;
            }
            if(j==nums.length)
                list.add(nums[i]);
        }
        System.out.println(list);*/
            list.add(nums[nums.length-1]);
        int lastGreatest=nums[nums.length-1];
        for(int i=nums.length-2;i>=0;i--)
        {
            if(lastGreatest < nums[i])
            {
                list.add(nums[i]);
                lastGreatest=nums[i];
            }
        }
        System.out.println(list);
    }
}
