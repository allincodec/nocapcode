package org.allincodec.java.slidingWindow;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * Minimum Window Substring
 *
 * <h2>Problem Statement</h2>
 * Given two strings s and t, find the smallest substring of s that contains every
 * character of t (including duplicates), in any order. Return an empty string if no
 * such window exists. Solved with a variable-size sliding window: the right pointer
 * expands to satisfy the requirement, then the left pointer contracts to minimize the
 * window while it remains valid.
 * <p>
 * Operation:
 * 1. T every character to match without any order then
 * 2. For a substring we need to know when to end and start [startIndex, endIndex]
 *
 * <h3>Example</h3>
 * <pre>
 * s = "ABAACBBA", t = "ABC" -> "ACBB"
 * </pre>
 */
public class MinWindow {

    public static String minWindow(String s, String t) {
        String ans = "";

        char[] chars = t.toCharArray();
        Map<Character, Integer> m = new HashMap<>();
        for (char ch : chars) {
            m.merge(ch, 1, (k, v) -> v + 1);
        }

        int required = m.size();
        int[] res = {-1, -1};
        int left = 0;
        int right = 0;

        Map<Character, Integer> window = new HashMap<>();
        AtomicInteger current = new AtomicInteger();

        while (right < s.length()) {
            char ch = s.charAt(right);

            if (m.containsKey(ch)) {
                window.compute(ch, (k, v) -> v == null ? 1 : v + 1);
                if (m.get(ch).equals(window.get(ch))) {
                    current.getAndIncrement();
                }
            }

            while (current.get() == required) {
                if (res[0] == -1 || (right - left + 1 < (res[1] - res[0] + 1))) {
                    res[0] = left;
                    res[1] = right;
                }

                char leftChar = s.charAt(left);
                if (m.containsKey(leftChar)) {
                    window.merge(leftChar, -1, Integer::sum);
                    if (window.get(leftChar) == 0) {
                        window.remove(leftChar);
                        current.getAndDecrement();
                    } else if (window.get(leftChar) < m.get(leftChar)) {
                        current.getAndDecrement();
                    }
                }
                left++;
            }
            right++;
        }
        return res[0] == -1 ? ans : s.substring(res[0], res[1]+1);
    }

    public static void main(String[] args) {
        System.out.println(minWindow("EFGABCD", "ACB"));
        System.out.println(minWindow("ABAACBBA", "ABC"));
        System.out.println(minWindow("ACBBACA", "ABA"));
        System.out.println(minWindow("AYZBBFHGFYGRBEHC", "ABC"));
        System.out.println(minWindow(
                "ABCDEF",
                "ABCDEF"));
    }
}
