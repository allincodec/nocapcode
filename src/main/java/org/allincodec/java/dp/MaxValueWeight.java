package org.allincodec.java.dp;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 0/1 Knapsack - Maximize Value Within Weight Capacity
 *
 * <h2>Problem Statement</h2>
 * Given arrays of item weights and values and a knapsack capacity, choose a subset of
 * items (each usable at most once) to maximize total value without exceeding the
 * capacity. Solved via top-down memoized recursion and a bottom-up 1D DP rolling
 * array. Also includes an unbounded-knapsack variant where items can be reused.
 *
 * <h3>Example</h3>
 * <pre>
 * weights = {96,43,28,...}, values = {359,963,465,...}, capacity = 383
 * -> maximum achievable value
 * </pre>
 */
public class MaxValueWeight {

    /**
     * we weights and values of items and a bag with capacity, we need to maximize the value of items in the bag
     * Constraints:
     * 1. we can use each item only once
     * 2. we have to maximize the value of items in the bag
     * <p>
     * Solution work find when we have sparse inputs, reduced the unreachable states by using memoization
     * </p>
     */
    public int maxValue(int[] w, int[] v, int cap, int index, Map<String, Integer> mem) {
        if(index >= w.length || cap < 0) {
            return 0;
        }

        if(mem.containsKey(index + "," + cap)) {
            return mem.get(index + "," + cap);
        }

        int ansNotSelect = maxValue(w, v, cap, index+1, mem);
        int ansSelect = 0;
        if(cap >= w[index]) {
            ansSelect = v[index] + maxValue(w, v, cap - w[index], index + 1, mem);
        }
        int res = Math.max(ansSelect, ansNotSelect);
        mem.put(index + "," + cap, res);
        return res;
    }

    public int maxValue1D(int[] w, int[] v, int capacity) {
        int[] dp = new int[capacity+1];

        for(int i=0; i < w.length; i++) {
            int value = v[i];
            for (int cap = dp.length - 1; cap > 0 && cap >= w[i]; cap--) {
                dp[cap] = Math.max(dp[cap], value + dp[cap-w[i]]);
            }
        }
        return dp[capacity];
    }

    /**
     * Unbounded Knapsack
     * @param A
     * @param B
     * @param C
     * @return
     */
    public int solve(int A, int[] B, int[] C) {
        /**
         problem is unbounded
         B is values
         C is weight
         A is max capcity
         **/

        int[] dp = new int[A + 1];
        for(int i=0; i < B.length; i++) {
            for(int c=C[i]; c < dp.length; c++) {
                dp[c] = Math.max(dp[c], B[i] + dp[c - C[i]]);
            }
        }

        System.out.println(Arrays.toString(dp));
        return dp[A];
    }

    public int dfs(Map<Integer, List<Integer>> al,  boolean[] visited, int current) {
        if(visited[current]) {
            return 0;
        }

        visited[current] = true;
        List<Integer> ns = al.get(current);

        if(ns == null || ns.isEmpty()) {
            return 0;
        }
        int ans =0;
        for(int n: ns){
            if(!visited[n]) {
                int subAns = 1 + dfs(al, visited, n);
                ans = Math.max(ans, subAns);
            }
        }

        visited[current] = false;
        return ans;
    }

    public static void main(String[] args) {
        MaxValueWeight maxValueWithWeights = new MaxValueWeight();
        int[] w = {96,43,28,37,92,5,3,54,93};
        int[] v = {359,963,465,706,146,282,828,962,492};
        int cap = 383;
        System.out.println(maxValueWithWeights.maxValue(w, v, cap, 0, new HashMap<>()));
        System.out.println(maxValueWithWeights.maxValue1D(w, v, cap));

        int A = 10;
        int[] B = {5};
        int[] C = {10};
//        System.out.println(maxValueWithWeights.solve(A, B, C));
    }

}
