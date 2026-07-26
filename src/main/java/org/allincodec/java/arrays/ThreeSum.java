package org.allincodec.java.arrays;

import java.util.*;

/**
 * 3Sum - Triplets Summing to a Target
 *
 * <h2>Problem Statement</h2>
 * Given an array of integers nums, find all unique triplets whose elements sum to a
 * given target (0 in the recursive variant). Includes both a backtracking/recursive
 * solution and an iterative two-pointer solution on a sorted array with duplicate
 * skipping.
 *
 * <h3>Example</h3>
 * <pre>
 * nums = {-2, 0, 0, 2, 2}, target = 0 -> [[-2, 0, 2]]
 * </pre>
 */
public class ThreeSum {

    public void threeSum(int[] nums, int index, int sum, List<Integer> curr, List<List<Integer>> res) {
        if(sum == 0 && curr.size() == 3) {
            List<Integer> temp = List.copyOf(curr);
            res.add(temp);
            return;
        }
        
        if(index >= nums.length || curr.size() >= 3) {
            return;
        }
        curr.add(nums[index]);
        threeSum(nums, index+1, sum + nums[index], curr, res);
        curr.removeLast();
        threeSum(nums, index+1, sum, curr, res);
    }

    public List<List<Integer>> threeSumIterative(int[] nums, int target) {
        List<List<Integer>> res = new ArrayList<>();
        String s1 ="abbsnsn";
        s1.substring(0, 3);
        Arrays.sort(nums);
        for(int i=0; i < nums.length-2; i++) {
            int subTarget = target - nums[i];
            if (i > 0 && nums[i] == nums[i - 1]) continue;
            int left =i+1;
            int right = nums.length - 1;
            while(left < right) {
                int sum = nums[left] + nums[right];
                if(sum == subTarget) {
                   res.add(List.of(nums[i], nums[left], nums[right]));
                   while(left < right && nums[left] == nums[left+1]) left++;
                   while(left < right && nums[right] == nums[right-1]) right--;
                   left++;
                   right--;
                } else if(sum < subTarget) {
                    left++;
                } else right--;
            }
        }

        return res;
    }

    public static void main(String[] args) {
        ThreeSum threeSum = new ThreeSum();
        int[] nums = {1, 2, -3, 4, -5, 6};
        int[] nums1 = {-2, 0, 0, 2, 2};
        List<List<Integer>> res = new ArrayList<>();
        threeSum.threeSum(nums, 0, 0, new ArrayList<>(), res);
        System.out.println(res);
        System.out.println("==========================================");
        System.out.println(threeSum.threeSumIterative(nums, 0));
        System.out.println(threeSum.threeSumIterative(nums1, 0));
    }

}
