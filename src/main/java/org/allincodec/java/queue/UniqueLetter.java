package org.allincodec.java.queue;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * First Non-Repeating Character in a Stream
 *
 * <h2>Problem Statement</h2>
 * Given a stream of characters (a string A processed one character at a time), for
 * each prefix of the string return the first character that has not repeated so far,
 * or '#' if every character seen so far has repeated. Uses a frequency count array
 * plus a deque of candidate characters, evicting from the front any character that
 * becomes a repeat.
 *
 * <h3>Example</h3>
 * <pre>
 * A = "abcabc" -> "aaabc#"
 * </pre>
 */
public class UniqueLetter {

    public String solve(String A) {
        int[] freq = new int[26];
        Deque<Character> q = new ArrayDeque<>();
        StringBuilder sb = new StringBuilder();

        for (char c : A.toCharArray()) {
            freq[c - 'a']++;
            q.offer(c);
            while (!q.isEmpty() && freq[q.peek() - 'a'] > 1) {
                q.poll();
            }
            sb.append(q.isEmpty() ? '#' : q.peek());
        }
        return sb.toString();
    }

    public static void main(String[] args) {
        UniqueLetter uq = new UniqueLetter();
        System.out.println(uq.solve("abcabc"));
        System.out.println(uq.solve("iergxwhddh"));
        System.out.println(uq.solve("jyhrcwuengcbnuchctluxjgtxqtfvrebveewgasluuwooupcyxwgl"));
        System.out.println(uq.solve("xxikrwmjvsvckfrqxnibkcasompsuyuogauacjrr"));
    }
}
