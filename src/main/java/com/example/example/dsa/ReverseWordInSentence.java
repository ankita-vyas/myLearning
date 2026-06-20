package com.example.example.dsa;

import java.util.Arrays;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class ReverseWordInSentence {

    public static void main(String args[])
    {
        String str="Hello My name is ankita";
        String[] strArray=str.split(" ");
        String finalWord="";

        for(String s:strArray)
        {
          String newWord= reverseWord(s,0,s.length()-1);
            finalWord = finalWord.concat(newWord).concat(" ");
        }

        System.out.println("Java Method " + finalWord);

        String reverse=Arrays.stream(str.split(" ")).map(
                w->IntStream.rangeClosed(0,w.length()-1).
                        mapToObj(i-> String.valueOf(w.charAt(w.length()-i-1))).collect(Collectors.joining())
        ).collect(Collectors.joining(" "));

        System.out.println("By Strream "+reverse);

    }

    private static String reverseWord(String s, int start, int end) {

        char[] chars = s.toCharArray(); // convert to mutable array

        while (start < end) {
            char temp = chars[start];
            chars[start] = chars[end];
            chars[end] = temp;
            start++;
            end--;
        }

        return new String(chars);
    }
}
