package org.allincodec.java.binarysearch;

/**
 * Search Insert Position
 *
 * <h2>Problem Statement</h2>
 * Given a sorted array of distinct integers A and a target value B, return the index
 * of B if it is found in the array. If not, return the index where it would be
 * inserted to keep the array sorted. Must run in O(log n) time via binary search.
 *
 * <h3>Example</h3>
 * <pre>
 * A = {1, 3, 5, 6}, B = 5 -> 2
 * A = {1, 3, 5, 6}, B = 2 -> 1
 * </pre>
 */
public class SearchInsert {

    public static int searchInsert(int[] A, int B) {
        int low = 0;
        int high = A.length-1;
        int mid = low + (high-low)/2;
        int result = -1;
        while(low <= high) {
             if(B > A[mid]) {
                low = mid+1;
                result = mid+1;
            } else if(B < A[mid]) {
                high = mid-1;
                result = mid;
            } else
                return mid;
            mid = (low + high)/2;
        }
        return result;
    }

    public static void main(String[] args) {
        System.out.println(searchInsert(new int[]{1, 3, 5, 6}, 5));
        System.out.println(searchInsert(new int[]{1, 4, 9}, 10));
        System.out.println(searchInsert(new int[]{141, 144, 145, 154, 229, 235, 243, 266, 344, 351, 466, 499, 512, 565, 641, 675, 690, 726, 805, 879, 978, 986 }, 65));
    }
}
