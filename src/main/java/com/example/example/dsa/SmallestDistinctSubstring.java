package com.example.example.dsa;

import java.util.HashSet;
import java.util.Set;

class SmallestDistinctSubstring {
    public static String smallestDistinctSubstring(String s) {

        // Step 1: count distinct chars in original string
        Set<Character> set = new HashSet<>();
        for(char c : s.toCharArray())
            set.add(c);

        int required = set.size();
        String answer = s; // worst case whole string

        // Step 2: check all substrings
        for(int i = 0; i < s.length(); i++) {
            Set<Character> temp = new HashSet<>();
            for(int j = i; j < s.length(); j++) {
                temp.add(s.charAt(j));

                // Step 3: when substring contains all distinct chars
                if(temp.size() == required) {
                    String sub = s.substring(i, j + 1);
                    if(sub.length() < answer.length())
                        answer = sub;
                    break; // no need to expand more for this starting point
                }
            }
        }

        return answer;
    }

    public static void main(String[] args) {
        System.out.println(smallestDistinctSubstring("aabcbcdbca"));
    }
}

