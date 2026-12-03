package com.example.example.dsa;

import java.util.*;

public class TripletsSumToZero {

    public static void main(String args[]) {
        int nums[]={-4,-1,-1,0,1,2};
        int i = 0, n = nums.length;
        Arrays.sort(nums); //-4,-1,-1,0,1,2
        List<List<Integer>> list = new ArrayList<>();


        for (i = 0; i < n - 2; i++) {
            int j = i + 1;
            int k = n - 1;
            if (i > 0 && nums[i] == nums[i - 1]) continue;

            while (j < k) {
                int sum = nums[i] + nums[j] + nums[k];

                if (sum == 0) {
                    list.add(Arrays.asList(nums[i], nums[j], nums[k]));

                    while (j < k && nums[j] == nums[j + 1]) j++;
                    while (j < k && nums[k] == nums[k - 1]) k--;
                    j++;
                    k--;
                } else if (sum < 0) {
                    j++;
                } else
                    k--;
            }
        }
        System.out.println(list);
    }
}