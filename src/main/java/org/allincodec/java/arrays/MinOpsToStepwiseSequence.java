package org.allincodec.java.arrays;

/**
 * Minimum Operations to Make Array a Stepwise (Consecutive) Sequence
 *
 * <h2>Problem Statement</h2>
 * Given an array of integers nums, find the minimum number of +1/-1 unit operations
 * required to transform it into a strictly consecutive sequence, either ascending
 * (nums[i] = start + i) or descending (nums[i] = start - i), for some starting value.
 * Return the minimum total operations across both directions.
 *
 * <h3>Example</h3>
 * <pre>
 * nums = {5, 7, 9, 4, 11} -> minimum operations to make consecutive
 * </pre>
 */
public class MinOpsToStepwiseSequence {

    public static int minOpsToStepwiseSequence(int[] nums) {
        int ops = 0;

        int startAsc = 0;
        int startDesc = 0;
        int minOps = Integer.MAX_VALUE;

        for(int i=0; i < nums.length; i++) {
            startAsc = Math.max(startAsc, nums[i] - i);
            startDesc = Math.max(startDesc, nums[i] + i);
        }

        for(int i=0; i < nums.length; i++) {
           ops += Math.abs(startAsc + i - nums[i]);
        }
        minOps = ops;

        ops = 0;
        for(int i=0; i < nums.length; i++) {
            ops += Math.abs(startDesc - i - nums[i]);
        }

        minOps = Math.min(minOps, ops);
        return minOps;
    }

    public static void main(String[] args) {
        int[] nums = {5, 7, 9, 4, 11};
        System.out.println(minOpsToStepwiseSequence(nums));
    }
}
