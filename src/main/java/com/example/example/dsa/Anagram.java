package com.example.example.dsa;

import java.util.HashMap;

public class Anagram {

    public static void main(String args[])
    {
        String str1="silent";
        String str2="listen";
        HashMap<Character,Integer> map1=new HashMap<>();
        HashMap<Character,Integer> map2=new HashMap<>();

        for(char c:str1.toCharArray())
        {
            map1.put(c,map1.getOrDefault(c,0)+1);
        }
        for(char c:str2.toCharArray())
        {
            map1.put(c,map2.getOrDefault(c,0)+1);
        }
        boolean result=map1.equals(map2);
    }
}
