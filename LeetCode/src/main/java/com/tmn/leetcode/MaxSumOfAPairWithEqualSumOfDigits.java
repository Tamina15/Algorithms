package com.tmn.leetcode;

import java.util.Arrays;
import java.util.HashMap;

/*
You are given a 0-indexed array nums consisting of positive integers. 
You can choose two indices i and j, such that i != j, 
and the sum of digits of the number nums[i] is equal to that of nums[j].

Return the maximum value of nums[i] + nums[j] that you can obtain 
over all possible indices i and j that satisfy the conditions. 

If no such pair of indices exists, return -1.
 */
public class MaxSumOfAPairWithEqualSumOfDigits {

    public static int maximumSum(int[] nums) {
        // Map sum digit to index
        HashMap<Integer, Integer> sumMap = new HashMap<>();
        // Map i index to j index
        HashMap<Integer, Integer> indexMap = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            int sum = sumDigits(nums[i]);
            System.out.print(sum + " ");
            if (!sumMap.containsKey(sum)) {
                sumMap.put(sum, i);
            } else {
                int iKey = sumMap.get(sum);
                if (!indexMap.containsKey(iKey)) {
                    // Add i and j to indexMap, smaller nums value as key
                    if (nums[i] < nums[iKey]) {
                        indexMap.put(i, iKey);
                        indexMap.remove(iKey);
                        // update sumMap to point to i (smaller value)
                        sumMap.put(sum, i);
                    } else {
                        indexMap.put(iKey, i);
                    }
                } else {
                    int jKey = indexMap.get(iKey);
                    if (nums[i] > nums[jKey]) {
                        // update indexMap to j -> current i
                        indexMap.put(jKey, i);
                        indexMap.remove(iKey);
                        // update sumMap to point to j
                        sumMap.put(sum, jKey);
                        sumMap.remove(iKey);
                    } else {
                        if (nums[i] > nums[iKey]) {
                            // update indexMap and sumMap to point to current i
                            indexMap.put(i, jKey);
                            indexMap.remove(iKey);
                            sumMap.put(sum, i);
                        }
                    }
                }
            }
        }
        System.out.println("");
        System.out.println(sumMap);
        System.out.println(indexMap);
        int max = -1;
        for (var entry : indexMap.entrySet()) {
            Integer key = entry.getKey();
            Integer value = entry.getValue();
            int sum = nums[key] + nums[value];
            if (sum > max) {
                max = sum;
            }
        }
        return max;
    }

    public static int sumDigits(int value) {
        int sum = 0;
        while (value > 0) {
            sum += value % 10;
            value = value / 10;
        }
        return sum;
    }

    public static void main(String[] args) {
        int[] nums = {243, 205, 369, 253, 72, 484, 300, 161, 188, 69, 309, 96, 226, 308, 252};
        System.out.println(Arrays.toString(nums));
        System.out.println(maximumSum(nums));
    }
}
