package org.allincodec;

import java.util.*;

/**
 * Generate All Six-Digit Palindromic Numbers
 *
 * <h2>Problem Statement</h2>
 * Given a set of digits, generate all possible six-digit palindromic numbers that can
 * be formed using those digits, where the first digit cannot be 0. A palindrome of
 * length 6 is fully determined by its first three digits, so only positions 0-2 are
 * chosen and mirrored into positions 5-3.
 */
public class SixDigitPalindrome {

    public static void sixDigitPalindromes(int[] nums, int p, List<List<Integer>> res, int[] curr) {
        if(p == 3) {
            res.add(Arrays.stream(curr)
                    .boxed()
                    .toList());
            return;
        }

        int start = (p == 0) ? 1 : 0;
        for(int i=start; i < nums.length; i++) {
            curr[p] = nums[i];
            curr[5-p] = nums[i];
            sixDigitPalindromes(nums, p+1, res, curr);
        }
    }


    public static void main(String[] args) {
        List<List<Integer>> s = new ArrayList<>();
        sixDigitPalindromes(new int[]{0, 1, 2, 3, 4, 5, 6, 7, 8, 9}, 0, s,  new int[6]);
        System.out.println(s);
    }

}
