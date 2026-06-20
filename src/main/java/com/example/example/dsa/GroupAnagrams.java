package com.example.example.dsa;

import java.util.*;

public class GroupAnagrams {
    public static List<List<String>> groupAnagrams(String[] strs) {
        if (strs == null || strs.length == 0) return new ArrayList<>();

        Map<String, List<String>> map = new HashMap<>();

        for (String str : strs) {
            char[] chars = str.toCharArray();
            Arrays.sort(chars);  // Sorted anagram key
            String key = new String(chars);

            // Group by sorted key
            // if (!map.containsKey(key)) {
            //    map.put(key, new ArrayList<>());
            //}
            //map.get(key).add(str);
            map.computeIfAbsent(key, k -> new ArrayList<>()).add(str);

//            if (!map.containsKey(key)) {
//                map.put(key, new ArrayList<>());
//            }
//            map.get(key).add(str);
        }

        return new ArrayList<>(map.values());
    }

    // For testing
    public static void main(String[] args) {
        String[] input = {"eat", "tea", "tan", "ate", "nat", "bat"};
        List<List<String>> result = groupAnagrams(input);

        for (List<String> group : result) {
            System.out.println(group);
        }
    }
}

