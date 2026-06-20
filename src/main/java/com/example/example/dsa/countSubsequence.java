package com.example.example.dsa;

public class countSubsequence {

    public static void main(String args[])
    {
        String str="abcaabcaa";
        String sub="abc";
            int index=0;
            int count=0;
        while((index=str.indexOf(sub,index))!=-1)
        {
            index++;
            count++;
        }
        System.out.println(count);
    }
}
/*
package com.example.example.dsa;

import java.util.Arrays;

public class CountSubsequenceMemo {

    public static void main(String[] args) {
        String str = "abcaabcaa";
        String sub = "abc";

        int result = countSubsequence(str, sub);
        System.out.println("Count: " + result);
    }



    public static int countSubsequence(String str, String sub) {
        int n = str.length();
        int m = sub.length();

        int[][] dp = new int[n + 1][m + 1];
        for (int[] row : dp) {
            Arrays.fill(row, -1);
        }

        return helper(str, sub, n, m, dp);
    }

    public static int helper(String str, String sub, int i, int j, int[][] dp) {
        // sub fully matched
        if (j == 0) {
            return 1;
        }

        // str finished but sub still left
        if (i == 0) {
            return 0;
        }

        if (dp[i][j] != -1) {
            return dp[i][j];
        }

        if (str.charAt(i - 1) == sub.charAt(j - 1)) {
            dp[i][j] = helper(str, sub, i - 1, j - 1, dp)
                    + helper(str, sub, i - 1, j, dp);
        } else {
            dp[i][j] = helper(str, sub, i - 1, j, dp);
        }

        return dp[i][j];
    }
}
*/
