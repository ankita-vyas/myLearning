package com.example.example.dsa;

import java.util.HashMap;

//Given a string composed of the characters B, D, U, and H,
// determine if the string is steady by checking whether
// each character appears exactly n/4 times,
// where n is the total length of the string.
// For example, the strings "HBDU" and "BBUDHUDH" are both considered steady.
public class SteadyStringChecker {

    public static void main(String args[])
    {
        String str="BBUDHUDH";
        int n=str.length();
        int target=n/4;
        boolean output;
        // Condition 1: Length must be divisible by 4
        if (n % 4 != 0) {
            output= false;
        }
        HashMap<Character,Integer> map=new HashMap<>();
        map.put('D',0);
        map.put('B',0);
        map.put('U',0);
        map.put('H',0);
        for(char c:str.toCharArray())
        {
            if (!map.containsKey(c)) {
                // Invalid character
                output= false;
            }
            map.put(c, map.get(c) + 1);
        }

        // Step 3: check required characters
       /* return map.getOrDefault('B', 0) == expected &&
                map.getOrDefault('D', 0) == expected &&
                map.getOrDefault('U', 0) == expected &&
                map.getOrDefault('H', 0) == expected;*/
        for(char c:"BUDH".toCharArray())
        {
            if(map.get(c) !=target)
                output=false;
        }
        output=true;
    }
}
