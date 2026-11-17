package com.tmn.leetcode;

import java.util.Random;

/*
You are given five integers cost1, cost2, costBoth, need1, and need2.

There are three types of items available:

An item of type 1 costs cost1 and contributes 1 unit to the type 1 requirement only.
An item of type 2 costs cost2 and contributes 1 unit to the type 2 requirement only.
An item of type 3 costs costBoth and contributes 1 unit to both type 1 and type 2 requirements.
You must collect enough items so that the total contribution toward type 1 
is at least need1 and the total contribution toward type 2 is at least need2.

Return an integer representing the minimum possible total cost to achieve these requirements.
 */
public class MinimumCostToAcquireRequiredItems {

    public static long minimumCost(int cost1, int cost2, int costBoth, int need1, int need2) {
        // Casting
        long c1 = cost1;
        long c2 = cost2;
        long cb = costBoth;

        // Buy type 1 for need 1 and type 2 for need 2
        long min = c1 * need1 + c2 * need2;

        // Buy type 3 for need 1 and type 2 for the leftover need 2 (0 if need2 < need1)
        long costa = c2 * Math.max(0, need2 - need1) + cb * need1;
        if (costa < min) {
            min = costa;
        }

        // Buy type 3 for need 2 and type 1 for the leftover need 1 (0 if need1 < need2)
        long costb = c1 * Math.max(0, need1 - need2) + cb * need2;
        if (costb < min) {
            min = costb;
        }

        // Buy type 3 for max of need 1 and need 2
        long sumBoth = cb * Math.max(need1, need2);
        if (sumBoth < min) {
            min = sumBoth;
        }

        return min;
    }

    public static void main(String[] args) {
        Random r = new Random();
        System.out.println(minimumCost(388168, 988887, 336014, 50411, 252237));
    }
}
