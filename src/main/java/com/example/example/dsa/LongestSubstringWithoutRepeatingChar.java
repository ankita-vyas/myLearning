package com.example.example.dsa;

import java.util.HashSet;

public class LongestSubstringWithoutRepeatingChar {

    public static void main(String args[])
    {
        String s="pwwkew";
        int l=0,r=0;
        HashSet<Character> h=new HashSet<>();
        int max=Integer.MIN_VALUE;
        int count=0;
        while(r<s.length()-1)
        {
            if(!h.contains(s.charAt(r)))
            {
                h.add(s.charAt(r));
               max=Math.max(max,r-l+1);
               r++;
            }
            else
            {

                h.remove(s.charAt(l));
                l++;
            }

        }
        System.out.println(max);
    }

}
