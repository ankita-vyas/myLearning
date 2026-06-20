package com.example.example.dsa;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ElementsGreaterThanRight {

    public static void main(String args[])
    {
        int num[]={17,1,5,3,8,2,6};
        int maxCount=num[num.length-1];
        int i;
        List<Integer> result=new ArrayList<>();
        result.add(num[num.length-1]);
        for(i= num.length-2;i>=0;i--)
        {

            if(num[i]>maxCount) {
                result.add(num[i]);
                maxCount = num[i];
            }
        }
        Collections.reverse(result);

        System.out.println(result.toString());
    }
}
