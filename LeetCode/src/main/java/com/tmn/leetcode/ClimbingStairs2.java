package com.tmn.leetcode;

import java.util.ArrayList;
import java.util.Arrays;

/*
You are climbing a staircase with n + 1 steps, numbered from 0 to n.

You are also given a 1-indexed integer array costs of length n, 
where costs[i] is the cost of step i.

From step i, you can jump only to step i + 1, i + 2, or i + 3. 
The cost of jumping from step i to step j is defined as: costs[j] + (j - i) * 2

You start from step 0 with cost = 0.

Return the minimum total cost to reach step n.
 */
public class ClimbingStairs2 {

    public static int climbStairs(int n, int[] costs) {
        int[] minCosts = new int[n + 1];
        Arrays.fill(minCosts, -1);
        minCosts[0] = 0;
        for (int i = 0; i < n; i++) {
            int minCost = minCosts[i];
            for (int a = 1; a <= 3; a++) {
                int j = i + a;
                if (j <= n) {
                    int cost = minCost + costs[j - 1] + (a * a);
                    if (minCosts[j] > cost || minCosts[j] == -1) {
                        minCosts[j] = cost;
                    }
                }
            }
        }
        return minCosts[n];
    }

    // print steps taken
    public static int climbStairs2(int n, int[] costs) {
        int[] steps = new int[n + 1];
        int[] minCosts = new int[n + 1];
        Arrays.fill(minCosts, -1);
        minCosts[0] = 0;
        for (int i = 0; i < n; i++) {
            int minCost = minCosts[i];
            for (int a = 1; a <= 3; a++) {
                int j = i + a;
                if (j <= n) {
                    int cost1 = minCost + costs[j - 1] + (a * a);
                    if (minCosts[j] > cost1 || minCosts[j] == -1) {
                        minCosts[j] = cost1;
                        steps[j] = i;
                    }
                }
            }
        }

        int nextStep = n;
        ArrayList<Integer> stepTaken = new ArrayList<>();
        while (nextStep > 0) {
            stepTaken.add(nextStep);
            nextStep = steps[nextStep];
        }
        stepTaken.add(nextStep);
        StringBuilder sb = new StringBuilder();
        int size = stepTaken.size() - 1;
        for (int i = size; i > 0; i--) {
            sb.append(stepTaken.get(i));
            sb.append(" -> ");
        }
        sb.append(stepTaken.get(0));
        // System.out.println(Arrays.toString(steps));
        System.out.println(sb.toString());

        return minCosts[n];
    }

    public static void main(String[] args) {
        int[] costs = {5, 1, 6, 2};
        System.out.println(climbStairs2(costs.length, costs));
    }
}
