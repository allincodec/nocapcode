package org.allincodec.java.kwaymerge;

import java.util.*;

/**
 * K-Way Merge of Sorted Lists
 *
 * <h2>Problem Statement</h2>
 * Given k sorted lists of integers, merge them into a single sorted list. A min-heap
 * tracks the current smallest unconsumed element across all lists (keyed by list
 * index and position), repeatedly extracting the minimum and advancing that list's
 * pointer.
 *
 * <h3>Example</h3>
 * <pre>
 * lists = [[1,4,5],[1,3,4],[2,6]] -> [1,1,2,3,4,4,5,6]
 * </pre>
 */
public class kwaymerge {

    public List<Integer> kWayMerge(List<List<Integer>> lists) {
        if (lists.isEmpty()) return Collections.emptyList();

        Queue<int[]> minHeap = new PriorityQueue<>(Comparator.comparingInt((int[] a) -> a[2]));

        // first all first elements of the lists to the min heap
        for (int i = 0; i < lists.size(); i++) {
            List<Integer> list = lists.get(i);
            if (!list.isEmpty()) {
                minHeap.offer(new int[]{i, 0, list.getFirst()});
            }
        }

        // now merge the lists

        List<Integer> result = new ArrayList<>();
        while (!minHeap.isEmpty()) {
            int[] current = minHeap.poll();
            int listIndex = current[0];
            int elementIndex = current[1];
            int value = current[2];
            result.add(value);
            // next element in the same list
            if (elementIndex + 1 < lists.get(listIndex).size()) {
                minHeap.offer(new int[]{listIndex, elementIndex + 1, lists.get(listIndex).get(elementIndex + 1)});
            }

        }
        return result;
    }

    public static void main(String[] args) {
        kwaymerge k = new kwaymerge();
        List<List<Integer>> lists = new ArrayList<>();
        lists.add(Arrays.asList(1, 4, 5));
        lists.add(Arrays.asList(1, 3, 4));
        lists.add(Arrays.asList(2, 6));
        System.out.println(k.kWayMerge(lists));
    }

}
