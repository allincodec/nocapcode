package org.allincodec.java.bitsmanipulation;

import java.util.ArrayList;
import java.util.List;

/**
 * Given an integer array where every element appears twice except for two elements that appear once,
 * return those two unique numbers.
 * Approach: XOR all elements to get xor of the two unique numbers, use the rightmost set bit
 * to partition array into two groups, XOR within each group to isolate each unique number.
 * Time: O(n), Space: O(1)
 */
public class SingleNumberTwos {

    public List<Integer> singleNumber(int[] nums) {
        List<Integer> ans = new ArrayList<>();
        int xor = 0;
        for(int num : nums) {
            xor ^= num;
        }
        int rightMostSetBit = (xor & xor-1) ^ xor;
        int x = 0, y = 0;
        for(int num : nums) {
            if((num & rightMostSetBit) == 0) {
                x ^= num;
            } else {
                y ^= num;
            }
        }
        ans.add(x);
        ans.add(y);
        return ans;
    }

    public static void main(String[] args) {
        SingleNumberTwos s = new SingleNumberTwos();
        System.out.println(s.singleNumber(new int[] {1, 2, 1, 3, 2, 4}));
    }
}
