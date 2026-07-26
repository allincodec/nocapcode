package org.allincodec.java.arrays;

import java.util.HashMap;
import java.util.Map;

/**
 * Subarray Sum Equals K
 *
 * <h2>Problem Statement</h2>
 * Given an array of integers nums and an integer target, return the total number of
 * contiguous subarrays whose elements sum up to target. Uses a running prefix sum
 * with a hash map of prefix-sum frequencies to count matches in O(n) time.
 *
 * <h3>Example</h3>
 * <pre>
 * nums = {3, 1, 5, 1, 4, 2, 8}, target = 2 -> count of subarrays summing to 2
 * </pre>
 */
public class SubArraySum {


    public int subArraySumCount(int[] nums, int target) {
        int count = 0;
        int n = nums.length;
        Map<Integer, Integer> psSeen = new HashMap<>();
        psSeen.put(0, 1); // prefix sum of 0 is seen once
        int prefixSum = 0;
        for(int i=0; i < nums.length; i++) {
            prefixSum += nums[i];

            int diff = prefixSum - target;
            if(psSeen.containsKey(diff)) {
                count += psSeen.get(diff);
            }
            psSeen.put(prefixSum, i);
        }

       return count;
    }

    public static void main(String[] args) {
        SubArraySum subArraySum = new SubArraySum();
        int[] nums = {3, 1, 5, 1, 4, 2, 8};
        int target = 2;
        System.out.println(subArraySum.subArraySumCount(nums, target));
    }
}
