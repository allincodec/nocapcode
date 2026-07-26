package org.allincodec.java.slidingWindow;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Longest Substring Without Repeating Characters
 *
 * <h2>Problem Statement</h2>
 * Given a string, find the length of the longest substring that does not contain any
 * repeating characters. A sliding window (tracked via a map of last-seen character
 * indices) expands to the right and contracts from the left whenever a repeat is
 * encountered.
 *
 * <h3>Example</h3>
 * <pre>
 * str = "abcdbea" -> longest substring without repeats, e.g. "cdbea" (length 5)
 * </pre>
 */
public class LongestSubstring {

    public int findLongestSubstring(String str) {
        int ans = -1;
        int n = str.length()-1;
        if( n == 1) {
            return 1;
        }

        int i =0;
        int index  = 0;
        Map<Character, Integer> map = new LinkedHashMap<>();
        while(i <= n) {
            char ch = str.charAt(i);
            // if duplicate then count the ans
            while(map.containsKey(ch)) {
                index = map.get(ch) + 1;
                map.remove(map.entrySet().iterator().next().getKey());
            }
            // else add the char and count++
            map.put(ch, i);
            ans = Math.max(ans, i - index+1);
            i++;
        }
        return ans;
    }

    public static void main(String[] args) {
        LongestSubstring longestSubstring = new LongestSubstring();
        longestSubstring.findLongestSubstring("abcdbea");
    }
}
