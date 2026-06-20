package com.example.example.dsa;

import java.util.*;

public class distinctElementFrom2List {

    public static void main(String args[])
    {
        List<Integer> l1=Arrays.asList(1,2,3,4,5,6);
        List<Integer> l2=Arrays.asList(4,5,6,7,8,9);

        Set<Integer> s1=new HashSet<>(l1);
        Set<Integer> s2=new HashSet<>(l2);

        s1.removeAll(s2);
        s2.removeAll(s1);

        List<Integer> newList=new ArrayList<>();
        newList.addAll(s1);
        newList.addAll(s2);

        System.out.println(newList);
    }
}
