package com.example.example.dsa;

import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class FindFirstDuplicate {

    public static void main(String args[])
    {
        int arr[]={21,1,3,5,3,2};
        List<Integer> list= Arrays.stream(arr).boxed().toList();
        Map<Integer,Integer> fre=new LinkedHashMap<>();

        for(int num:list)
        {
            fre.put(num,fre.getOrDefault(num,0)+1);
        }
        for(Map.Entry<Integer,Integer> entry:fre.entrySet())
        {
            if(entry.getValue()>1)
            {
                System.out.println(entry.getKey());
                break;
            }
        }
    }
}
