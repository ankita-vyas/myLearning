package com.example.example.dsa;

import java.util.HashMap;
import java.util.Map;

public class CompressaString {

    public static void main(String args[])
    {
        String s="aabcccccaaa";
        int c=1;
        String result="";
        for (int i=1;i<s.length();i++){

            if(s.charAt(i)==s.charAt(i-1)){

                c++;
            }
            else{

                result=result+s.charAt(i-1)+c;
                c=1;
            }

        }
//        Map<Character,Integer> map=new HashMap<>();
//        String output="";
//        for(int i=0;i<str.length();i++)
//        {
//            map.put(str.charAt(i),map.getOrDefault(str.charAt(i),0)+1);
//        }
//
//        for(Map.Entry<Character,Integer> m:map.entrySet())
//        {
//            output=output.concat(String.valueOf(m.getKey())).concat(String.valueOf(m.getValue()));
//        }
        String n=result.concat(String.valueOf(s.charAt(s.length() - 1))).concat(String.valueOf(c));

        System.out.println(n);
    }
}
