package org.allincodec.java.companies.concentrix.hackerank;

import java.util.*;

/**
 * Maximum Profit From Selling Items in Increasing Price Order With Category Bonus
 *
 * <h2>Problem Statement</h2>
 * Given a list of item prices and their categories, sell items strictly in
 * non-decreasing order of price. Each sale's profit equals its price multiplied by
 * the number of distinct categories seen so far (including the current item).
 * Maximize (here, compute) the total profit across all sales by processing items via
 * a min-heap ordered by price.
 *
 * <h3>Example</h3>
 * <pre>
 * prices = {1,2,6,4,3,5}, category = {2,2,2,1,3,3} -> total profit
 * </pre>
 */
public class MaxProfit {


    public long findMaxProfit(List<Integer> prices, List<Integer> category) {
        PriorityQueue<int[]> minHeap = new PriorityQueue<>(Comparator.comparingInt((int[] a) -> a[0])
                .thenComparingInt(a -> a[1]));

        for(int i=0; i < prices.size(); i++) {
            minHeap.offer(new int[]{prices.get(i), category.get(i)});
        }

        Set<Integer> categoriesSeen = new HashSet<>();
        long maxProfit = 0L;
        while(!minHeap.isEmpty()) {
            int[] current = minHeap.poll();
            int price = current[0];
            categoriesSeen.add(current[1]);
            maxProfit += (long)price * categoriesSeen.size();
        }
        return maxProfit;
    }

    public static void main(String[] args) {
        MaxProfit maxProfit = new MaxProfit();
        List<Integer> prices = List.of(1,2,6,4,3,5);
        List<Integer> category = List.of(2,2,2,1,3,3);
        System.out.println(maxProfit.findMaxProfit(prices, category));
    }
}
