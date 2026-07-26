package org.allincodec.java.dp.backtracking;

import java.util.Arrays;

/**
 * Maximum Product Subarray
 *
 * <h2>Problem Statement</h2>
 * Given an integer array nums, find the contiguous subarray (containing at least one
 * number) that has the largest product, and return that product. Because negative
 * numbers can flip a small product into a large one, both the running maximum and
 * running minimum ending at each index are tracked (Kadane's-style DP), alongside a
 * brute-force O(n^2) baseline.
 *
 * <h3>Example</h3>
 * <pre>
 * nums = {2, -5, 3, 1, -4, 0, -10, 2} -> maximum product subarray value
 * </pre>
 */
public class MaxProduct {


    public int findMaxProduct(int[] nums, int index, int currMax, int currMin, int globalMax) {
        if(index >= nums.length) {
            return globalMax;
        }

        int current = nums[index];
        int tempMax = Math.max(current, Math.max(currMin * current, current * currMax));
        int tempMin = Math.min(current, Math.min(currMin * current, current * currMax));
        currMax = tempMax;
        currMin = tempMin;

        globalMax = Math.max(currMax, globalMax);
        return findMaxProduct(nums, index+1, currMax, currMin, globalMax);
    }
    // brute force approach
    public int findMaxProduct(int[] nums) {
        int maxProduct= Integer.MIN_VALUE;
        for(int i=0; i < nums.length; i++) {
            int current = 1;
            for(int j=i; j < nums.length; j++) {
                current = current * nums[j];
                maxProduct = Math.max(maxProduct, current);
            }
        }
        return maxProduct;
    }

    public int findMaxProductKadane(int[] nums) {
        int currMax = nums[0];
        int currMin = nums[0];
        int globalMax = nums[0];

        for(int i=1; i < nums.length; i++) {
            int current = nums[i];
            int tempMax = Math.max(current, Math.max(current * currMin, current * currMax));
            int tempMin = Math.min(current, Math.min(current * currMin, current * currMax));
            currMax = tempMax;
            currMin = tempMin;
            globalMax = Math.max(globalMax, currMax);
        }

        return globalMax;
    }

    public static void main(String[] args) {
        MaxProduct maxProduct = new MaxProduct();
        int[] nums = {2, -5, 3, 1, -4, 0, -10, 2};
        System.out.println(maxProduct.findMaxProduct(nums, 1, nums[0], nums[0], nums[0]));
        System.out.println(maxProduct.findMaxProduct(nums));
        System.out.println(maxProduct.findMaxProductKadane(nums));
    }
}
