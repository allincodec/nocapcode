package org.allincodec.java.binarysearch;

/**
 * Given a sorted array of integers A of size N and an integer B,
 * where array A is rotated at some pivot unknown beforehand.
 * <p>
 * For example, the array [0, 1, 2, 4, 5, 6, 7] might become [4, 5, 6, 7, 0, 1, 2].
 * Your task is to search for the target value B in the array. If found, return its index; otherwise, return -1.
 * You can assume that no duplicates exist in the array.

 * NOTE: You are expected to solve this problem with a time complexity of O(log(N)).
 * </p>
 *
 * #Constraints
 * 1 <= N <= 1000000
 * 1 <= A[i] <= 109
 * All elements in A are Distinct.
 *
 * search for 4
 *
 * m = 3 [7]
 * a[m] > A[l] & a[m] < a[h]
 * [4, 5, 6, 7, 0, 1, 2, 3]
 *
 * a[m] < a[h] & a[m] < a[l]
 * [5, 6, 7, 0, 1, 2, 3, 4]
 *
 * a[m] < a[l] & a[m] < a[h]
 * [6, 7, 0, 1, 2, 3, 4, 5]
 *
 * [3, 4, 5, 6, 7, 0, 1, 2]
 *
 */
public class Search {

    // if a[0] > a[n-1] then rotated array
    public void search(int[] A, int B) {
        int l = 0;
        int h = A.length-1;
        int index =-1;

        while(l<=h) {
            int m = l + (h-l)/2;
            if(A[m] == B) {
                index = m;
                break;
            }

            // check which half is sorted
            // left half is sorted
            if(A[m] > A[l]) {
                // check if B is in left half
                if(B >= A[l] && B <= A[m]) {
                    h = m-1;
                } else {
                    l= m+1;
                }
            }
            //right half is sorted
            else {
               if(B >= A[m] && B <= A[h]) {
                   l = m+1;
               } else {
                   h = m-1;
               }
            }
        }
    }

    public static void main(String[] args) {
        Search s = new Search();
//        s.search(new int[] {4, 5, 6, 7, 0, 1, 2, 3}, 4);
//        s.search(new int[] {5, 6, 7, 0, 1, 2, 3, 4}, 4);
//        s.search(new int[] {3, 4, 5, 6, 7, 0, 1, 2}, 4);
//        s.search(new int[] {0, 1, 2, 3, 4, 5, 6, 7}, 2);
//        s.search(new int[] {0, 1, 2, 3, 4, 5, 6, }, 2);
        s.search(new int[] {9, 10, 11, 12, 14, 15, 17, 19, 24, 25, 30, 39, 40, 44, 46, 48, 51, 53, 54, 56, 59, 60, 69, 70, 73, 75, 80, 87, 88, 89, 92, 93, 97, 99, 104, 107, 109, 110, 111, 117, 123, 124, 125, 126, 127, 128, 135, 136, 137, 141, 148, 153, 154, 161, 166, 167, 169, 175, 177, 180, 181, 182, 185, 186, 189, 193, 198, 202, 1, 2, 6, 7}, 198);

    }

}
