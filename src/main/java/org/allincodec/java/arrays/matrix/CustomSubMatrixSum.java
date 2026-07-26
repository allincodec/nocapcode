package org.allincodec.java.arrays.matrix;

/**
 * Range Sum Query for Multiple Sub-Matrices
 *
 * <h2>Problem Statement</h2>
 * Given a 2D matrix A (1-indexed) and multiple queries, each specifying the top-left
 * (B[i], C[i]) and bottom-right (D[i], E[i]) corners of a sub-matrix, return the sum
 * of elements within each queried sub-matrix. A 2D prefix-sum matrix is precomputed
 * once so each query is answered in O(1).
 *
 * <h3>Example</h3>
 * <pre>
 * A = {{5,17,100,11},{0,0,2,8}}, query (1,1)-(2,2) -> sum of that sub-matrix
 * </pre>
 */
public class CustomSubMatrixSum {

    public int[] solve(int[][] A, int[] B, int[] C, int[] D, int[] E) {

        int rows = A.length;
        int cols = A[0].length;
        int[][] P = new int[rows][cols];

        P[0][0] = A[0][0];
        // sum of first row
        for(int j=1; j < cols; j++) {
            P[0][j] = P[0][j-1] + A[0][j];
        }

        // sum of first cols
        for(int i=1; i < rows; i++) {
            P[i][0] = P[i-1][0] + A[i][0];
        }

        //prefix sum
        for(int i=1; i < rows; i++) {
            for(int j=1; j < cols; j++) {
                P[i][j] = P[i-1][j] + P[i][j-1] - P[i-1][j-1] + A[i][j];
            }
        }


        int[] res = new int[B.length];
        int index = 0;
        for(int i=0; i < B.length; i++) {
            int r1 = B[i] - 1;
            int c1 = C[i] - 1;
            int r2 = D[i] - 1;
            int c2 = E[i] - 1;
            int top = r1 > 0 ? P[r1-1][c2] : 0;
            int left = c1 > 0 ? P[r2][c1-1] : 0;
            int corner = (c1 > 0 & r1 > 0 ) ? P[r1-1][c1-1] : 0;
            res[index] = P[r2][c2] - top - left + corner;
            index++;
        }
        return res;
    }


    public static void main(String[] args) {
        CustomSubMatrixSum customSubMatrixSum = new CustomSubMatrixSum();

        int[][] A = {
                {5, 17, 100, 11},
                {0, 0, 2, 8}
        };
        int[] B = {1, 1};
        int[] C = {1, 4};
        int[] D = {2, 2};
        int[] E = {2, 4};
        customSubMatrixSum.solve(A,B,C,D,E);
    }

}
