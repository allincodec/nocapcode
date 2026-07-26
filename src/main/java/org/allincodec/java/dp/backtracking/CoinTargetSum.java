package org.allincodec.java.dp.backtracking;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

/**
 * Coin Change — Count all ways to reach a target sum using given coin denominations.
 *
 * <p><b>Why not Greedy?</b><br>
 * Greedy requires two properties: optimal substructure AND greedy choice property.
 * While optimal substructure holds here (solution to target depends on solutions to smaller targets),
 * the greedy choice property does NOT hold for arbitrary coin denominations.
 *
 * <p>Counter-example: coins = [1, 3, 4], target = 6
 * <ul>
 *   <li>Greedy (pick largest first): 4 + 1 + 1 = 3 coins</li>
 *   <li>Optimal: 3 + 3 = 2 coins</li>
 * </ul>
 * Picking the locally largest coin does not lead to the globally optimal solution.
 * This forces us to explore all possibilities — which is what backtracking + DP does.
 */
public class CoinTargetSum {


    // when order does not matter
    public int noOfways(int[] coins, int target, int index, List<Integer> res) {
        if(target == 0) {
            System.out.println(res);
            return 1;
        }
        if(index >= coins.length) {
            return 0;
        }
        if(coins[index] > target) {
            return noOfways(coins, target, index+1, res);
        }

        // selection
        res.add(coins[index]);
        int select  = noOfways(coins, target-coins[index], index, res);
        res.removeLast();
        select += noOfways(coins, target, index+1, res);
        return select;
    }


    public int noOfwaysWithOrder(int target, int[] coins, List<Integer> res) {
        if(target == 0) {
            System.out.println(res);
            return 1;
        }
        int count = 0;
        for(int i=0; i < coins.length; i++) {
            if(coins[i] <= target) {
                res.add(coins[i]);
                count += noOfwaysWithOrder(target-coins[i], coins, res);
                res.removeLast();
            }
        }
        return count;
    }


    /**
     * Count ways to reach target using memoization.
     *
     * <p>Key: "target,index" — same (target, index) pair always yields the same count,
     * so we cache it instead of recomputing on overlapping subproblems.
     *
     * <p>Time: O(n * target) — each (index, target) pair computed once.
     * Space: O(n * target) for the memo map + O(target) recursion stack.
     *
     * @param coins  coin denominations
     * @param target remaining sum to achieve
     * @param index  current coin index (ensures order does not matter)
     * @param memo   cache of already computed (target, index) results
     * @return number of ways to reach target from this state
     */
    public int noOfwaysMemo(int[] coins, int target, int index, Map<String, Integer> memo) {
        if (target == 0) return 1;
        if (index >= coins.length) return 0;

        String key = target + "," + index;
        if (memo.containsKey(key)) return memo.get(key);

        int ways = 0;
        if (coins[index] <= target) {
            // select: reuse same coin (unlimited supply)
            ways += noOfwaysMemo(coins, target - coins[index], index, memo);
        }
        // skip: move to next coin
        ways += noOfwaysMemo(coins, target, index + 1, memo);

        memo.put(key, ways);
        return ways;
    }

    public static void main(String[] args) {
        CoinTargetSum coinTargetSum = new CoinTargetSum();
        int[] coins = {4,1,3,2};
        int target = 12;
        coinTargetSum.noOfways(coins, target, 0, new ArrayList<>());
        System.out.println("With fixed element");
        coinTargetSum.noOfways(coins, target-4, 0, new ArrayList<>(List.of(4)));

        System.out.println("With memoization: " + coinTargetSum.noOfwaysMemo(coins, target, 0, new HashMap<>()));

        // when order matters so in recursive call start recurive stack with each coin
       // coinTargetSum.noOfwaysWithOrder(target, coins, new ArrayList<>());
    }

}
