package org.allincodec.java.slidingWindow;

import java.util.HashMap;
import java.util.Map;

/**
 * Minimum Window Subsequence
 *
 * <h2>Problem Statement</h2>
 * Given strings s1 and s2, find the minimum contiguous substring of s1 such that s2
 * is a subsequence of that substring (characters must appear in the same relative
 * order, not necessarily contiguously). Return an empty string if no such window
 * exists. Uses a forward scan to find a window where s2 fully matches, then a
 * backward scan to shrink the window to its tightest valid start.
 *
 * <h3>Example</h3>
 * <pre>
 * s1 = "abcdebdde", s2 = "bde" -> "bcde"
 * </pre>
 */
public class MinWindowSubsequence {

    public static String minWindow(String s1, String s2) {
        int i = 0, j = 0;
        int minLen = Integer.MAX_VALUE;
        String result = "";

        while (i < s1.length()) {
            // Forward: match s2 in order
            if (s1.charAt(i) == s2.charAt(j)) j++;

            if (j == s2.length()) {
                int end = i;
                j--;
                // Backward: shrink from the right to find the tightest start
                while (j >= 0) {
                    if (s1.charAt(i) == s2.charAt(j)) j--;
                    i--;
                }
                i++; // i is now the start of the window
                if (end - i + 1 < minLen) {
                    minLen = end - i + 1;
                    result = s1.substring(i, end + 1);
                }
                j = 0;
            }
            i++;
        }
        return result;
    }
}
