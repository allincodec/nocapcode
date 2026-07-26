package org.allincodec.java.arrays;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;


/**
 * Two Sum - All Pairs Summing to Target
 *
 * <h2>Problem Statement</h2>
 * Given an array of integers nums and an integer target, return all unique pairs of
 * elements that add up to target. The array is sorted and a two-pointer scan finds
 * every valid pair in O(n log n) time.
 *
 * <h3>Example</h3>
 * <pre>
 * nums = {1, 2, 3, 4}, target = 5 -> [[1, 4], [2, 3]]
 * </pre>
 */
public class TwoSum {

    public List<List<Integer>> twoSum(int[] nums, int target) {
        List<List<Integer>> res = new ArrayList<>();
        Arrays.sort(nums);
        int left = 0;
        int right = nums.length - 1;
        while (left < right) {
            int sum = nums[left] + nums[right];
            if (sum == target) {
                res.add(List.of(nums[left], nums[right]));
            }
            else if (sum < target) left++;
            else right--;
        }
        return res;
    }

    public static void main(String[] args) {
        TwoSum ts = new TwoSum();

        // Basic case: one pair
        System.out.println(ts.twoSum(new int[]{1, 2, 3, 4}, 5));        // [[1,4],[2,3]]

        // Multiple pairs
        System.out.println(ts.twoSum(new int[]{1, 2, 3, 4, 5}, 6));     // [[1,5],[2,4]]

        // No pairs
        System.out.println(ts.twoSum(new int[]{1, 2, 3}, 10));           // []

        // Negative numbers
        System.out.println(ts.twoSum(new int[]{-3, -1, 0, 2, 4}, 1));   // [[-1,2]]

        // Mixed negative and positive, multiple pairs
        System.out.println(ts.twoSum(new int[]{-4, -2, 0, 2, 4}, 0));   // [[-4,4],[-2,2]]

        // Duplicates in input
        System.out.println(ts.twoSum(new int[]{1, 1, 2, 3}, 2));        // [[1,1]]

        // Target is zero
        System.out.println(ts.twoSum(new int[]{-3, -1, 1, 3}, 0));      // [[-3,3],[-1,1]]

        // Single element — no pair possible
        System.out.println(ts.twoSum(new int[]{5}, 10));                 // []

        // Two elements that sum to target
        System.out.println(ts.twoSum(new int[]{3, 7}, 10));             // [[3,7]]

        // Two elements that don't sum to target
        System.out.println(ts.twoSum(new int[]{3, 7}, 5));              // []
    }
}
