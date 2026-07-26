package org.allincodec.java.arrays;

import java.util.Arrays;

/**
 * Merge Two Sorted Arrays Without Extra Space
 *
 * <h2>Problem Statement</h2>
 * Given two sorted arrays arr1 and arr2, rearrange elements between them (in place,
 * without using extra space) so that arr1 contains the smaller half of all elements
 * and arr2 contains the larger half, with both arrays individually sorted. Two
 * approaches are shown: an in-place swap-and-bubble approach, and the classic gap
 * method (Shell-sort-style gap sequence) treating the two arrays as one logical array.
 *
 * <h3>Example</h3>
 * <pre>
 * arr1 = {1, 5, 9, 10}, arr2 = {2, 3, 8}
 * -> arr1 = {1, 2, 3, 5}, arr2 = {8, 9, 10}
 * </pre>
 */
public class SwapSort {

    public void swapSort(int[] arr1, int[] arr2) {

        // let sort the element using swap in arr1;
        int pointer = 0;
        for(int i=0; i < arr1.length; i++) {
            int curr = arr1[i];

            if(curr > arr2[pointer]) {
                int temp = arr1[i];
                arr1[i] = arr2[pointer];
                arr2[pointer] = temp;

                int index = pointer;
                while(index + 1 < arr2.length ) {
                    if(arr2[index] >= arr2[index+1]) {
                        int t = arr2[index];
                        arr2[index] = arr2[index+1];
                        arr2[index+1] = t;
                    } else {
                        break;
                    }
                    index++;
                }
            }
        }
    }


    public static void gapMethod(int[] arr1, int[] arr2) {
        int m = arr1.length;
        int n = arr2.length;
        for (int gap = (m+n+1)/2; gap > 0; gap = gap == 1 ? 0 : (gap+1)/2) {
            for (int i = 0; i + gap < m+n; i++) {
                int j = i + gap;
                int[] a = i < m ? arr1 : arr2;
                int ai = i < m ? i : i-m;

                int[] b = j < m ? arr1 : arr2;
                int bi = j < m ? j : j-m;

                if (a[ai] > b[bi]) {
                    int temp = a[ai];
                    a[ai] = b[bi];
                    b[ai] = temp;
                }
            }
        }
    }

    public static void main(String[] args) {
        SwapSort swapSort = new SwapSort();
        int[] arr1 = {1, 5, 9, 10};
        int[] arr2 = {2, 3, 8};
        gapMethod(arr1, arr2);
        System.out.println("Sorted arr1: " + Arrays.toString(arr1)); // [1, 2, 3, 5]
        System.out.println("Sorted arr2: " + Arrays.toString(arr2)); // [1, 2, 3, 5]


    }
}
