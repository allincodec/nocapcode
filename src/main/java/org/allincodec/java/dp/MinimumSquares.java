package org.allincodec.java.dp;

import java.util.ArrayList;
import java.util.List;

/**
 * Minimum Count of Perfect Squares Summing to N
 *
 * <h2>Problem Statement</h2>
 * Given an integer A, return the minimum count of perfect square numbers (1, 4, 9,
 * 16, ...) whose sum equals A. Solved bottom-up: for each value i, try subtracting
 * every perfect square less than or equal to i and take the best (minimum) result.
 *
 * <h3>Example</h3>
 * <pre>
 * A = 12 -> 3  (4 + 4 + 4)
 * </pre>
 */
public class MinimumSquares {

    public int countMinSquares(int A) {
        int[] dp = new int[A+1];
        dp[0] = 0;
        dp[1] = 1;
        for(int i=2; i <=A; i++) {
            List<Integer> perfectSquares = findPerfectSquares(i);
            int min = Integer.MAX_VALUE;
            for (int square : perfectSquares) {
                min = Math.min(dp[i - square] + 1, min);
            }
            dp[i] = min;
        }

        return dp[A];
    }

    List<Integer> findPerfectSquares(int n) {
        List<Integer> perfectSquares = new ArrayList<>();
        for(int i=1; i * i <= n; i++) {
            perfectSquares.add(i*i);
        }
        return perfectSquares;
    }

     public static void main(String[] args) {
         MinimumSquares m = new MinimumSquares();
         System.out.println(m.countMinSquares(12));
     }

}
