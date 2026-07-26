package org.allincodec.java.binarysearch;

/**
 * Search a 2D Matrix
 *
 * <h2>Problem Statement</h2>
 * Given a 2D matrix A where each row is sorted in ascending order and the first
 * element of each row is greater than the last element of the previous row, determine
 * whether a target value B exists in the matrix. Returns the column index within the
 * identified row (or -1 if not found), using a row scan followed by binary search
 * within the candidate row.
 *
 * <h3>Example</h3>
 * <pre>
 * A = {{23, 30, 34, 50}}, B = 34 -> found at column index 2
 * </pre>
 */
public class SearchMatrix {

    public int searchMatrix(int[][] A, int B) {
        // lets first found out the row which could have this value
        int cols = A[0].length;
        int rows = A.length;
        int targetRow = -1;
        for(int i=0; i < rows; i++) {
            if (B >= A[i][0] && B <= A[i][cols-1]) {
                targetRow = i;
                break;
            }
        }

        if(targetRow !=-1) {
            int l = 0;
            int h = cols-1;

            while(l<=h) {
                int m = l + (h-l)/2;

                if(A[targetRow][m] == B) {
                    System.out.println("Value found at index [" + targetRow + "," + m + "] value is::" + A[targetRow][m]);
                    return m;
                } else if( B > A[targetRow][m]) {
                    l = m+1;
                } else {
                    h = m-1;
                }
            }
        }

        return -1;
    }

    public static void main(String[] args) {
        int[][] mat = new int[][]{
                {23, 30, 34, 50}
        };

        int rows = mat.length;
        int cols = mat[0].length;

        System.out.println(rows + " " + cols);

        SearchMatrix sm = new SearchMatrix();
        sm.searchMatrix(mat, 34);
    }
}
