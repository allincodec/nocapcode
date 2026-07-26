package org.allincodec.java.arrays.matrix;

import java.util.Arrays;

/**
 * Sub-Matrix Sum Queries and Sum of All Sub-Matrices
 *
 * <h2>Problem Statement</h2>
 * Given a 2D matrix, support range sum queries over an arbitrary rectangular
 * sub-matrix defined by corners (x1,y1)-(x2,y2), using: (1) a brute-force per-query
 * traversal, and (2) a row-wise prefix-sum matrix for faster queries. Additionally,
 * compute the sum of the sums of every possible sub-matrix within the matrix using a
 * full 2D prefix-sum matrix.
 *
 * <h3>Example</h3>
 * <pre>
 * mat = {{1,2,3,10},{4,5,6,11},{7,8,9,12}}, query (1,1)-(2,3) -> sum of that region
 * </pre>
 */
public class SubMatrixSum {

    /**
     * for each query Q we need to do that O(MXN) traversal
     * time complexity: O(Q*M*N)
     *
     */
    public int bruteForce(int[][] mat, int x1, int y1, int x2, int y2) {
        validCoordinates(x1, y1, x2, y2, mat);

        // valid paramater
        int sum = 0;
        for(int i=x1; i <=x2; i++) {
            for(int j =y1; j <=y2; j++) {
                   sum+= mat[i][j];
            }
        }
        return sum;
     }

    /**
     * TC: O(M*N + N*Q)
     */
     public int prefixSumMatrix(int[][] mat, int x1, int y1, int x2, int y2) {
         int rows = rows(mat);
         int cols = cols(mat);

         validCoordinates(x1, y1, x2, y2, mat);

         int[][] prefixSumMatrix = new int[mat.length][mat[0].length];
         for(int i=0; i < rows; i++) {
             for(int j=0; j < cols; j++) {
                 prefixSumMatrix[i][j] = j > 0 ? prefixSumMatrix[i][j - 1] + mat[i][j] : mat[i][j];
             }
         }

        printMat(prefixSumMatrix);
        int sum = 0;
        for(int i=x1; i <=x2; i++) {
             sum += prefixSumMatrix[i][y2] - (y1 > 0 ?prefixSumMatrix[i][y1-1] : 0);
        }
        return sum;
     }

     public void printMat(int[][] mat) {
         System.out.println("matrix = " + Arrays.deepToString(mat));;
     }


     public int sumOfSubMatrices(int[][] mat) {
         int rows = rows(mat);
         int cols = cols(mat);

         int[][] P = new int[mat.length][mat[0].length];
         P[0][0] = mat[0][0];
         // sum of first row
         for(int j=1; j < cols; j++) {
             P[0][j] = P[0][j-1] + mat[0][j];
         }

         // sum of first column
         for(int i=1; i < rows; i++) {
             P[i][0] = P[i-1][0] + mat[i][0];
         }

         for(int r1=1; r1 < mat.length; r1++) {
             for(int c1=1; c1 < mat[r1].length; c1++) {
                 P[r1][c1] = P[r1-1][c1] + P[r1][c1-1] - P[r1-1][c1-1] + mat[r1][c1];
             }
         }

        int totalSum = 0;

         for(int r1=0; r1 < mat.length; r1++) {
             for (int c1 = 0; c1 < mat[r1].length; c1++) {
               for(int r2=r1; r2 < rows; r2++) {
                   for(int c2=c1; c2 < cols; c2++) {
                       int top = r1 > 0 ? P[r1-1][c2] : 0;
                       int left = c1 > 0 ? P[r2][c1-1] : 0;
                       int corner = (c1 > 0 & r1 > 0 ) ? P[r1-1][c1-1] : 0;

                       totalSum += P[r2][c2] - top - left + corner;
                   }
               }
             }
         }
         //

         return totalSum;
     }

    public static void main(String[] args) {
        int[][] input = {
                {1,2,3,10},
                {4,5,6,11},
                {7,8,9,12}
        };

        int[][] input2 = {
                {1,5,2,3},
                {7,2,3,4},
                {3,4,3,5},
                {8,4,2,3}
        };


        int[][] input3 = {
                {1,5,2},
                {7,2,3},
                {3,4,2}
        };

        int[][] A = {
                {5, 17, 100, 11},
                {0, 0, 2, 8}
        };
        SubMatrixSum sb = new SubMatrixSum();
//        System.out.println(sb.bruteForce(input,1,1, 2,3));
//        System.out.println(sb.prefixSumMatrix(input,1,1, 2,3));
//        System.out.println(sb.bruteForce(input2,1,1, 2,3));
//        System.out.println(sb.prefixSumMatrix(input2,1,1, 2,3));
//        System.out.println(sb.prefixSumMatrix(input3,0,0, 2,2));

//        System.out.println(sb.sumOfSubMatrices(input3));
        System.out.println(sb.sumOfSubMatrices(A));
    }


    public int rows(int[][] mat) {
        return mat.length;
    }

    public int cols(int[][] mat) {
        return mat[0].length;
    }

    private void validCoordinates(int x1, int y1, int x2, int y2, int[][] mat) {
        int rows = rows(mat);
        int cols = cols(mat);

        if(x1 < 0 || x1 >= rows || x2 < 0 || x2 >= rows || y1 < 0 || y1 >= cols || y2 < 0 || y2 >= cols ) {
            throw new RuntimeException("invalid parameter provided");
        }
    }

}
