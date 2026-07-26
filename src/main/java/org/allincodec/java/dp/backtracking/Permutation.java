package org.allincodec.java.dp.backtracking;

import java.util.ArrayList;
import java.util.List;

/**
 * Generate All Permutations of a String
 *
 * <h2>Problem Statement</h2>
 * Given a string of distinct characters, generate all possible permutations of its
 * characters. Two backtracking approaches are shown: one that swaps characters
 * in-place, and one that builds each permutation with a "used" marker array and a
 * StringBuilder.
 *
 * <h3>Example</h3>
 * <pre>
 * s = "abc" -> ["abc", "acb", "bac", "bca", "cab", "cba"]
 * </pre>
 */
public class Permutation {

    public void permutationRecursive(char[] chars, int index, List<String> result) {
            if(index == chars.length)  {
                result.add(new String(chars));
                return;
            }

            for(int i=index; i < chars.length; i++) {
                swap(chars, index, i);
                permutationRecursive(chars, index + 1, result);
                swap(chars, index, i);
            }
    }

    public void permutationOther(char[] chars, boolean[] used, StringBuilder sb, List<String> result) {
        if(sb.length() == chars.length)  {
            result.add(sb.toString());
            return;
        }

        for(int i=0; i < chars.length; i++) {
            if(used[i]) continue;
            used[i] = true;
            sb.append(chars[i]);
            permutationOther(chars, used, sb, result);
            sb.deleteCharAt(sb.length() - 1); // unchoose
            used[i] = false;
        }
    }


    public void permutationN(char[] chars, int index, List<String> result) {


        permutationN(chars, index + 1, result);
    }

    public void swap(char[] chars, int i, int j) {
        char temp = chars[i];
        chars[i] = chars[j];
        chars[j] = temp;
    }

    public static void main(String[] args) {
        Permutation permutation = new Permutation();
        List<String> result = new ArrayList<>();
        String s = "abc";
        permutation.permutationRecursive(s.toCharArray(),  0, result);
        System.out.println(result);
        result.clear();
        permutation.permutationOther(s.toCharArray(),  new boolean[s.length()], new StringBuilder(), result);
        System.out.println(result);
    }
}
