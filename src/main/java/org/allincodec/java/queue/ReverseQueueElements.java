package org.allincodec.java.queue;

import java.util.Arrays;
import java.util.LinkedList;
import java.util.Queue;

/**
 * Reverse the First K Elements of an Array Using a Queue
 *
 * <h2>Problem Statement</h2>
 * Given an array A and an integer B, reverse the order of the first B elements of the
 * array using a queue as the intermediate data structure, leaving the remaining
 * elements untouched.
 *
 * <h3>Example</h3>
 * <pre>
 * A = {1, 2, 3, 4, 5}, B = 3 -> {3, 2, 1, 4, 5}
 * </pre>
 */
public class ReverseQueueElements {

    public int[] solve(int[] A, int B) {
        Queue<Integer> q = new LinkedList<>();
        for(int i=0; i < B; i++) {
            q.offer(A[i]);
        }
        while(!q.isEmpty()) {
            int val = q.poll();
            A[B-1] = val;
            B--;
        }
        return A;
    }

    public static void main(String[] args) {
            ReverseQueueElements r = new ReverseQueueElements();
            System.out.println(Arrays.toString(r.solve(new int[]{1, 2, 3, 4, 5}, 3)));
    }
}
