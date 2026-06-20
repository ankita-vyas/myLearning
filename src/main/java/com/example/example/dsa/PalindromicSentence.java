package com.example.example.dsa;

import java.util.Locale;

public class PalindromicSentence {
    public static void main(String[] args) {
        String input = "A man, a plan, a canal: Panama";
        boolean result = isPalindromicSentence(input);
        System.out.println("Is palindrome: " + result);
    }

    static boolean isPalindromicSentence(String s) {
        boolean result=true;
        String clean=s.replaceAll("[^A-Za-z]","").toLowerCase(Locale.ROOT);

        for(int i=0;i<clean.length();i++) {
            if (clean.charAt(i) != clean.charAt(clean.length() - i-1))
                return false;
        }
        return result;
    }

    }
