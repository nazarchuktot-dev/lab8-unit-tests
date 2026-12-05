 package com.kpi.lab8;

public class AlgorithmUtils {

    public static int findMinPositive(int[] array) {
        if (array == null || array.length == 0) {
            return -1;
        }
        int min = Integer.MAX_VALUE;
        for (int item : array) {
            if (item <= 0) {
                return -1;
            }
            if (item < min) {
                min = item;
            }
        }
        return min;
    }

    public static int sumNegativeArray(int[] array) {
        if (array == null || array.length == 0) {
            return 0;
        }
        int sum = 0;
        for (int item : array) {
            if (item >= 0) {
                return 0;
            }
            sum += item;
        }
        return sum;
    }

    public static long fibonacci(int n) {
        if (n < 0) {
            return -1;
        }
        if (n <= 1) {
            return n;
        }
        long prev = 0;
        long curr = 1;
        for (int i = 2; i <= n; i++) {
            long next = prev + curr;
            prev = curr;
            curr = next;
        }
        return curr;
    }

    public static double calculateCurrent(double voltage, double resistance) {
        if (resistance <= 0 || voltage < 0) {
            return -1.0;
        }
        return voltage / resistance;
    }
}