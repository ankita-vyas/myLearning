package com.example.example.dsa;

public class EliminationShootingRange {

    public static long totalScore(long n) {
        long sumAll = n * (n + 1) / 2;
        long L = highestPowerOfTwo(n);
        return sumAll - L;
    }

    private static long highestPowerOfTwo(long n) {
        long p = 1;
        while (p * 2 <= n) {
            p *= 2;
        }
        return p;
    }

    public static void main(String[] args) {
        long n1 = 5;
        System.out.println("Total Score (n = 5): " + totalScore(n1)); // Expect 4? Let's see.

        long n2 = 13;
        System.out.println("Total Score (n = 13): " + totalScore(n2)); // 83
    }
}

