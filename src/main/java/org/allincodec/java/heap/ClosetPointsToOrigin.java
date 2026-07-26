package org.allincodec.java.heap;

import java.util.Arrays;
import java.util.Comparator;
import java.util.PriorityQueue;
import java.util.Queue;

/**
 * You are developing a feature for Zomato that helps users find the nearest restaurants
 * to their current location. It uses GPS to determine the user's location and has access
 * to a database of restaurants, each with its own set of coordinates in a two-dimensional
 * space representing their geographical location on a map. The goal is to identify the
 * "B" closest restaurants to the user.
 *
 * <p>Given a list of restaurant locations A (each represented by [x, y] coordinates)
 * and an integer B, return the B closest points to the origin (0, 0).</p>
 *
 * <p>Distance formula (Euclidean): sqrt((x1-x2)^2 + (y1-y2)^2)</p>
 *
 * <p>The answer may be returned in any order and is guaranteed to be unique.</p>
 *
 * <pre>
 * Example 1: A = [[1,3],[-2,2]], B = 1  → [[-2,2]]
 * Example 2: A = [[1,-1],[2,-1],[3,3],[-2,4]], B = 3  → [[1,-1],[2,-1],[3,3]]
 * </pre>
 */
public class ClosetPointsToOrigin {

    public static void main(String[] args) {
        int[][] input1 = {{1, 3}, {-2, 2}};
        int[][] input2 = {{1, -1}, {2, -1}, {3, 3}, {-2, 4}};
        ClosetPointsToOrigin closetPointsToOrigin = new ClosetPointsToOrigin();
        System.out.println(Arrays.toString(closetPointsToOrigin.solve(input1, 1)));
        System.out.println(Arrays.toString(closetPointsToOrigin.solve(input2, 3)));
    }

    private int[][] solve(int[][] A, int B) {
        int[][] result = new int[B][2];
        Queue<int[]> maxHeap = new PriorityQueue<>(Comparator.comparing((int[] point) ->distanceFromOrigin(point[0], point[1], 0, 0)).reversed());
        for (int[] ints : A) {
            double currentDistance = distanceFromOrigin(ints[0], ints[1], 0, 0);
            double maxDistance = maxHeap.isEmpty() ? Double.MAX_VALUE : distanceFromOrigin(maxHeap.peek()[0], maxHeap.peek()[1], 0, 0);

            if(maxHeap.size() == B  && currentDistance < maxDistance) {
                maxHeap.remove();
            }

            if(maxHeap.size() < B) {
                maxHeap.offer(ints);
            }
        }

        // update the results
        for(int[] ints: maxHeap) {
            result[--B] = ints;
        }
        return result;
    }

    public double distanceFromOrigin(int x1, int y1, int x2, int y2) {
        return Math.sqrt((x2-x1)*(x2-x1) + (y2-y1)*(y2-y1));
    }

}
