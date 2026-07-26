package org.allincodec.java.dp;

import java.util.concurrent.atomic.AtomicInteger;

/**
 * Count Non-Adjacent Subsequence Pattern Matches
 *
 * <h2>Problem Statement</h2>
 * Given a string str and a shorter pattern string, count the number of ways to pick
 * characters from str (in order, as a subsequence) that spell out pattern, with the
 * constraint that no two consecutively picked characters in str may be adjacent to
 * each other (i.e., there must be a gap between consecutively chosen indices).
 * Includes both a recursive/backtracking solution and a bottom-up DP solution.
 *
 * <h3>Example</h3>
 * <pre>
 * str = "catatapult", pattern = "cat" -> count of valid non-adjacent matches
 * </pre>
 */
public class WordPatternMatch {

    AtomicInteger count = new AtomicInteger(0);

    public void patternMatchingSubSequenceRecursive(String str, String pattern, int startIndex, int lastIndex, int patternIndex, StringBuilder sb) {

        if(sb.toString().equals(pattern)) {
            System.out.println("Pattern found: " + sb.toString());
            count.incrementAndGet();
            return;
        }

        if(patternIndex >= pattern.length()) {
            return;
        }



        for(int i=startIndex; i < str.length(); i++) {
            if(str.charAt(i) == pattern.charAt(patternIndex) && (lastIndex == -1 || i - lastIndex != 1)) {
                sb.append(str.charAt(i));
                patternMatchingSubSequenceRecursive(str, pattern, i+1, i, patternIndex+1, sb);
                sb.deleteCharAt(sb.length()-1);
            }
        }
    }


    public int patternMatchingSubSequenceDp(String str, String pattern) {
        int n = str.length();
        int m = pattern.length();

        // dp[i][j] = ways to match pattern[j:] using str[i:], with str[i] itself banned from being used
        int[][] dp = new int[n + 2][m + 1];

        for (int i = 0; i <= n + 1; i++) {
            dp[i][m] = 1;
        }

        for (int i = n - 1; i >= 0; i--) {
            for (int j = m - 1; j >= 0; j--) {
                dp[i][j] = dp[i + 1][j];
                if (str.charAt(i) == pattern.charAt(j)) {
                    dp[i][j] += dp[i + 2][j + 1];
                }
            }
        }

        return dp[0][0];
    }


    public static void main(String[] args) {
        String pattern = "cat";
        String str = "catatapult";

        WordPatternMatch wordPatternMatch = new WordPatternMatch();
        wordPatternMatch.patternMatchingSubSequenceRecursive(str, pattern, 0, -1, 0, new StringBuilder());
        System.out.println("Count of pattern matches: " + wordPatternMatch.count.get());
        System.out.println("DP count: " + wordPatternMatch.patternMatchingSubSequenceDp(str, pattern));
    }
}
