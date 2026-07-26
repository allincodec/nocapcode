package org.allincodec.java.heap;

import java.util.Comparator;
import java.util.List;
import java.util.PriorityQueue;
import java.util.Queue;

/**
 * Kth Largest Element in an Array
 *
 * <h2>Problem Statement</h2>
 * Given a list of integers and an integer k, find the kth largest element in the list
 * (kth largest in sorted descending order). Uses a min-heap of all elements and pops
 * the smallest k-1 times to leave the kth largest at the top.
 *
 * <h3>Example</h3>
 * <pre>
 * list = {3, 1, 5, 12, 2, 11, 4}, k = 3 -> 5
 * </pre>
 */
public class KthLargest {


    public static int KthLargestElement(List<Integer> list, int k) {

        Queue<Integer> q = new PriorityQueue<>(Comparator.naturalOrder());
        for(int i : list) {
            q.offer(i);
        }

        while(!q.isEmpty()) {
            int current = q.poll();
            if(k == 1) {
                return current;
            }
            k--;
        }

        return -1;
    }

    public static void main(String[] args) {
        List<Integer> list = List.of(3, 1, 5, 12, 2, 11, 4);
        System.out.println("Kth Largest Element: " + KthLargestElement(list, 1));
        System.out.println("Kth Largest Element: " + KthLargestElement(list, 3));
        System.out.println("Kth Largest Element: " + KthLargestElement(list, 5));
    }
}
