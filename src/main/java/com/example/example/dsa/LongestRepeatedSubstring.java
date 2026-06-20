package com.example.example.dsa;

import java.util.*;

public class LongestRepeatedSubstring {
    public static void main(String[] args) {
        String s = "abcababcab";
        String lrs = findLRS(s);
        int freq = countOccurrences(s, lrs);

        System.out.println("Longest repeated substring: " + lrs);
        System.out.println("Frequency: " + freq);
    }

    static String findLRS(String s) {
        int n = s.length();
        String[] suffixes = new String[n];

        // Step 1: Generate suffix array
        for (int i = 0; i < n; i++) {
            suffixes[i] = s.substring(i);
        }

        // Step 2: Sort suffix array
        Arrays.sort(suffixes);

        // Step 3: Find longest common prefix (LCP) between adjacent suffixes
        String lrs = "";
        for (int i = 0; i < n - 1; i++) {
            String lcp = longestCommonPrefix(suffixes[i], suffixes[i + 1]);
            if (lcp.length() > lrs.length()) {
                lrs = lcp;
            }
        }
        System.out.println(lrs);
        return lrs;
    }

    static String longestCommonPrefix(String a, String b) {
        int len = Math.min(a.length(), b.length());  //abcd   cd
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < len && a.charAt(i) == b.charAt(i); i++) {
            sb.append(a.charAt(i));
        }
        return sb.toString();
    }

    static int countOccurrences(String str, String sub) {
        int count = 0, idx = 0;
        while ((idx = str.indexOf(sub, idx)) != -1) {
            count++;
            idx += 1; // move forward to count overlapping
        }
        return count;
    }
}
