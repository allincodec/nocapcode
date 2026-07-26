package org.allincodec.java.intervals;

import java.util.*;

/**
 * Merge Overlapping Intervals
 *
 * <h2>Problem Statement</h2>
 * Given an array of intervals where each interval is represented as [start, end],
 * merge all overlapping intervals and return an array of the non-overlapping
 * intervals that cover all the intervals in the input. Intervals are first sorted by
 * start time, then merged in a single pass.
 *
 * <h3>Example</h3>
 * <pre>
 * intervals = {{15,18},{1,3},{8,11},{2,6}} -> {{1,6},{8,11},{15,18}}
 * </pre>
 */
public class MergeIntervals {

    public int[][] mergeIntervals(int[][] intervals) {
        Arrays.sort(intervals, Comparator.comparingInt((int[] a) -> a[0]));

        LinkedList<int[]> mergedIntervals = new LinkedList<>();
        mergedIntervals.add(new int[]{intervals[0][0],intervals[0][1]});
        for(int end=1; end < intervals.length; end++) {
            if(mergedIntervals.getLast()[1] >= intervals[end][0]) {
                mergedIntervals.getLast()[1] = Math.max(mergedIntervals.getLast()[1], intervals[end][1]);
            } else {
                mergedIntervals.add(new int[]{intervals[end][0], intervals[end][1]});
            }
        }
        return mergedIntervals.toArray(new int[mergedIntervals.size()][]);
    }

    public static void main(String[] args) {
            MergeIntervals mergeIntervals = new MergeIntervals();
            int[][] intervals = {
                    {15, 18},
                    {1, 3},
                    {8, 11},
                    {2, 6}
            };
            int[][] res = mergeIntervals.mergeIntervals(intervals);
    }
}
