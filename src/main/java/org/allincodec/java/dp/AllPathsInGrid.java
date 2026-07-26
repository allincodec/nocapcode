package org.allincodec.java.dp;

/**
 * Unique Paths in a Grid
 *
 * <h2>Problem Statement</h2>
 * Given a grid of size m x n, a robot starts at the top-left corner and can only move
 * right or down at each step. Count the total number of unique paths to reach the
 * bottom-right corner. Solved with top-down memoized recursion.
 *
 * <h3>Example</h3>
 * Input: m = 3, n = 3
 * Output: 6
 * Explanation: Let the given input 3*3 grid is filled as such:
 * A B C
 * D E F
 * G H I
 * The possible unique paths which exists to reach 'I' from 'A' following above conditions are as follows:
 * ABCFI, ABEHI, ADGHI, ADEFI, ADEHI, ABEFI.
 */
public class AllPathsInGrid {

    public int countPaths(int i, int j, int m, int n, int[][] dp) {
        if (i == m - 1 && j == n - 1) {
            return 1;
        }

        if (i >= m || j >= n) {
            return 0;
        }

        if (dp[i][j] != -1) {
            return dp[i][j];
        }

        int right = countPaths(i+1, j , m, n, dp);
        int down = countPaths(i, j+1, m, n, dp);

        return dp[i][j] = right + down;
    }

    public static void main(String[] args) {
        int m = 3, n = 3;
        int[][] dp = new int[m][n];
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                dp[i][j] = -1;
            }
        }
        AllPathsInGrid allPathsInGrid = new AllPathsInGrid();
        System.out.println(allPathsInGrid.countPaths(0, 0, m, n, dp));
    }
}
