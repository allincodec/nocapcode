package org.allincodec.java.binarysearch;

/**
 * Find a Peak Element
 *
 * <h2>Problem Statement</h2>
 * Given an integer array A, find a peak element - an element that is strictly greater
 * than its neighbors (edge elements are compared against their single neighbor only).
 * Solve it in O(log n) using binary search by moving toward the side with the larger
 * neighbor.
 *
 * <h3>Example</h3>
 * <pre>
 * A = {6, 7, 8, 9, 1, 2, 3, 6, 5} -> 9 is a peak element
 * </pre>
 */
public class PeakElement {

    public static int peakElement(int[] A) {
        int ans = -1;
        int l = 0;
        int h = A.length - 1;

        if (A.length == 1) {
            return A[l];
        } else if (A[l] >= A[1]) {
            return A[l];
        } else if (A[h] >= A[h - 1]) {
            return A[h];
        } else {
            while (l <= h) {
                int m = l + (h - l) / 2;
                if (A[m] > A[m - 1] && A[m] > A[m + 1]) {
                    ans = A[m];
                    break;
                } else if (A[m] > A[m - 1]) {
                    l = m + 1;
                } else {
                    h = m - 1;
                }
            }
        }
        return ans;
    }

    public static void main(String[] args) {
        System.out.println(peakElement(new int[]{6, 7,8,9, 1, 2, 3, 6, 5}));
    }
}
