package org.allincodec.java.dp;

/**
 * Longest Common Subsequence
 *
 * <h2>Problem Statement</h2>
 * Given two strings s1 and s2, find the length of their longest common subsequence
 * (a sequence that appears in both strings in the same relative order, not necessarily
 * contiguous), and reconstruct the actual subsequence from the DP table.
 *
 * <h3>Example</h3>
 * <pre>
 * s1 = "ABCDEF", s2 = "ACEXF" -> LCS = "ACEF", length = 4
 * </pre>
 */
public class LCS {


    public int longestCommonSubsequence(String s1, String s2) {
        int[][] dp = new int[s1.length()+1][s2.length()+1];

        for(int i=1; i <=s1.length(); i++) {
            for(int j=1; j<=s2.length(); j++) {
                if (s1.charAt(i-1) == s2.charAt(j-1)) {
                    dp[i][j] = 1 + dp[i-1][j-1];
                } else {
                    dp[i][j] = Math.max(dp[i-1][j], dp[i][j-1]);
                }
            }
        }


        System.out.println(extractString(dp, s1, s2));
        return dp[s1.length()][s2.length()];
    }

    public String extractString(int[][] dp, String s1, String s2) {
        int m = s1.length();
        int n = s2.length();

        StringBuilder sb = new StringBuilder();
        while(m > 0 && n > 0) {
            if(s1.charAt(m-1) == s2.charAt(n-1)) {
                sb.append(s1.charAt(m-1));
                m--;
                n--;
            } else if(dp[m][n-1] > dp[m-1][n]) {
                n--;
            } else {
                m--;
            }
        }
        return sb.reverse().toString();
    }


    public static void main(String[] args) {
        LCS lcs = new LCS();
        System.out.println(lcs.longestCommonSubsequence("ABCDEF", "ACEXF"));
    }

}
