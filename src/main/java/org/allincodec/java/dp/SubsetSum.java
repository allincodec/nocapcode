package org.allincodec.java.dp;

/**
 * Subset Sum
 *
 * <h2>Problem Statement</h2>
 * Given an array of integers nums and a target sum, determine whether there exists a
 * subset of nums whose elements add up exactly to the target. Solved via recursion
 * that, at each index, branches into "skip" and "include" choices.
 *
 * <h3>Example</h3>
 * <pre>
 * nums = {1, 2, 3}, sum = 7 -> false (max achievable sum is 6)
 * </pre>
 */
public class SubsetSum {
    public boolean isSubSetSum(int[] nums, int sum) {
        return isSubSetSum(nums, 0, sum);
    }

    public boolean isSubSetSum(int[] nums, int index, int sum) {
        if(sum == 0) {
            return true;
        }
        if(index >= nums.length) {
            return false;
        }
        return isSubSetSum(nums, index+1, sum) || isSubSetSum(nums, index+1, sum - nums[index]);
    }

    public static void main(String[] args) {
        SubsetSum s = new SubsetSum();
        System.out.println(s.isSubSetSum(new int[] {1, 2, 3}, 7));
    }
}
