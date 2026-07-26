package org.allincodec.java.dp.backtracking;

import java.util.HashMap;
import java.util.Map;

/**
 * Minimum Cost to Fill a Food Capacity (Unbounded Knapsack)
 *
 * <h2>Problem Statement</h2>
 * Given a required fill capacity fCap, and for each dish its fill-capacity
 * contribution (dCap) and cost, find the minimum total cost of dishes needed to
 * exactly reach fCap, where each dish type can be used an unlimited number of times.
 * Solved with plain backtracking and a memoized variant.
 *
 * <h3>Example</h3>
 * <pre>
 * fCap = 2, dCap = {2, 1, 3}, cost = {2, 5, 3} -> minimum cost to reach capacity 2
 * </pre>
 */
public class MinCostDish {


    public int minCost(int fCap, int[] dCap, int[] cost, int index) {
        if(index >= dCap.length || fCap < 0) {
            return Integer.MAX_VALUE;
        }
        if(fCap == 0) {
            return 0;
        }

        int notSelected = minCost(fCap, dCap, cost, index+1);// dont want to choose the current dish

        int selected = Integer.MAX_VALUE;
        if(dCap[index] <= fCap) {
            int costF =  minCost(fCap - dCap[index],
                    dCap, cost, index);
            if(costF != Integer.MAX_VALUE) {
                selected = cost[index] + costF;
            }
        }

        return Math.min(selected, notSelected);
    }

    public int minCostMem(int fCap, int[] dCap, int[] cost, int index, Map<String,Integer> mem) {
        if(index >= dCap.length || fCap < 0) {
            return Integer.MAX_VALUE;
        }
        if(fCap == 0) {
            return 0;
        }

        if(mem.containsKey(fCap + "," + index)) {
            return mem.get(fCap + "," + index);
        }

        int notSelected = minCostMem(fCap, dCap, cost, index+1, mem);// dont want to choose the current dish

        int selected = Integer.MAX_VALUE;
        if(dCap[index] <= fCap) {
            int costF =  minCostMem(fCap - dCap[index], dCap, cost, index, mem);
            if(costF != Integer.MAX_VALUE) {
                selected = cost[index] + costF;
            }
        }
        int res = Math.min(selected, notSelected);
        mem.put(fCap + "," + index, res);
        return res;
    }

    public static void main(String[] args) {
        MinCostDish minCostDish = new MinCostDish();
        int fCap = 2;
        int[] B = {2, 1, 3};
        int[] C = {2, 5, 3};
        System.out.println(minCostDish.minCostMem(fCap, B, C, 0, new HashMap<>()));
    }
}
