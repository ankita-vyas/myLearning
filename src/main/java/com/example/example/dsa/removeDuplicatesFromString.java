package com.example.example.dsa;

import java.util.HashSet;

public class removeDuplicatesFromString {

    public static void main(String args[])
    {
        String str="abccda";
        HashSet<Character> re=new HashSet<>();
        int i=0;
        StringBuffer sb=new StringBuffer();
        while(i<str.length())
        {
            if(re.contains(str.charAt(i)))
                i++;
            else {
                sb.append(str.charAt(i));
                re.add(str.charAt(i));
                i++;
            }

        }
        System.out.println(sb);

    }
}
