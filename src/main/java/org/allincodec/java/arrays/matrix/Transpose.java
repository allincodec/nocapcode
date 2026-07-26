package org.allincodec.java.arrays.matrix;

import java.util.ArrayDeque;
import java.util.Queue;

/**
 * Matrix Transpose
 *
 * <h2>Problem Statement</h2>
 * Given a 2D matrix A, compute its transpose (rows become columns and vice versa).
 * Includes an in-place variant for square matrices (no extra space) and a variant
 * that allocates a new result matrix for the general (non-square) case.
 *
 * <h3>Example</h3>
 * <pre>
 * A = {{1,2},{3,4}} -> transpose = {{1,3},{2,4}}
 * </pre>
 */
public class Transpose {

    public int[][] transposeSameSize(int[][] A) {

        // same size matrix not extra space
        //(i,j) -> (j, 1) left to right
        for(int i=0; i < A.length; i++) {
            int j = i+1;
            while( j < A[0].length) {
                int temp = A[i][j];
                A[i][j] = A[j][i];
                A[j][i] = temp;
                j++;
            }
        }

        return A;
    }


    public int[][] transpose(int[][] A) {

        // same size matrix not extra space

        int[][] res = new int[A[0].length][A.length];
        for(int i=0; i < A.length; i++) {
            int j = 0;
            while( j < A[0].length) {
                res[j][i] = A[i][j];
                j++;
            }
        }

        return res;
    }

    public static void main(String[] args) {
        int[][] input = {
                {1, 2, 3, 4},
                {5, 6, 7, 8},
                {9, 10, 11, 12},
                {13, 14, 15, 16}
        };

        Transpose t = new Transpose();
        t.transpose(input);
    }
}
