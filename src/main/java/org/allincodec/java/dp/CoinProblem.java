package org.allincodec.java.dp;

import java.util.Arrays;

/**
 * Coin Change Variants (Unbounded Knapsack)
 *
 * <h2>Problem Statement</h2>
 * Given an array of coin denominations and a target amount, with unlimited supply of
 * each coin: (1) count the number of distinct ways to make the target amount, (2)
 * find the minimum number of coins needed to make the target amount, and (3) find the
 * maximum number of coins that can be used to make the target amount.
 *
 * <h3>Example</h3>
 * <pre>
 * coins = {4, 3, 2}, target = 6 -> ways, min coins, max coins to reach 6
 * </pre>
 */
public class CoinProblem {


    public int numberOfWays(int[] coins, int target) {
        int[] dp = new int[target+1];
        dp[0] = 1;
        for(int i=0; i < coins.length; i++) {
            for (int j = coins[i]; j < dp.length; j++) {
                dp[j] = dp[j] + dp[j - coins[i]] ;
            }
        }
        return dp[target];
    }

    public int minCoins(int[] coins, int target) {
        int[] dp = new int[target+1];
        Arrays.fill(dp, Integer.MAX_VALUE);
        dp[0] = 0;
        for(int i=0; i < coins.length; i++) {
            for (int j = coins[i]; j < dp.length; j++) {
                if(dp[j-coins[i]] != Integer.MAX_VALUE) {
                    dp[j] = Math.min(dp[j], dp[j - coins[i]] + 1);
                }
            }
        }
        return dp[target];
    }

    public int maxCoins(int[] coins, int target) {
        int[] dp = new int[target+1];
        dp[0] = 0;
        for(int i=0; i < coins.length; i++) {
            for (int j = coins[i]; j < dp.length; j++) {
                dp[j] = Math.max(dp[j], dp[j - coins[i]] + 1);
            }
        }
        return dp[target];
    }

    public static void main(String[] args) {
        int[] coins = {4,3,2};
        int target = 6;
        CoinProblem coinProblem = new CoinProblem();
        System.out.println(coinProblem.numberOfWays(coins, target));
        System.out.println("Min coins to make target = " + target);
        System.out.println(coinProblem.minCoins(coins, target));
        System.out.println("Max coins to make target = " + target);
        System.out.println(coinProblem.maxCoins(coins, target));
    }
}
