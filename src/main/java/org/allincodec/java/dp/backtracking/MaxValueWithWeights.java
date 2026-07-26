package org.allincodec.java.dp.backtracking;

import java.util.HashMap;
import java.util.Map;

/**
 * 0/1 Knapsack - Pure Backtracking Solution
 *
 * <h2>Problem Statement</h2>
 * Given item weights and values and a knapsack capacity, find the maximum total value
 * obtainable by selecting a subset of items (each usable at most once) without
 * exceeding the capacity. This is the un-memoized backtracking baseline (exponential
 * time) for the 0/1 knapsack problem, exploring the include/exclude choice at every
 * item.
 *
 * <h3>Example</h3>
 * <pre>
 * weights = {96,43,28,...}, values = {359,963,465,...}, capacity = 383
 * -> maximum achievable value
 * </pre>
 */
public class MaxValueWithWeights {

    /**
     * Constraints:
     * 1. we can use each item only once
     * 2. we have to maximize the value of items in the bag
     */
    public int maxValue(int[] w, int[] v, int cap, int index) {
        if(index >= w.length || cap < 0) {
            return 0;
        }

        int ansNotSelect = maxValue(w, v, cap, index+1);
        int ansSelect = 0;
         if(cap >= w[index]) {
            ansSelect = v[index] + maxValue(w, v, cap - w[index], index + 1);
         }
        int res = Math.max(ansSelect, ansNotSelect);
        return res;
    }


    public static void main(String[] args) {
        MaxValueWithWeights maxValueWithWeights = new MaxValueWithWeights();
        int[] w = {96,43,28,37,92,5,3,54,93};
        int[] v = {359,963,465,706,146,282,828,962,492};
        int cap = 383;
        System.out.println(maxValueWithWeights.maxValue(w, v, cap, 0)); // expec
    }
}
