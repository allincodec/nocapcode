package org.allincodec.java.arrays;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class NextGreaterPalindrome {

    public static void nextGreaterPalindromeBruteForce(String s, int fixIndex, int index, List<String> palindromes, String actualString) {
        if(index  >= s.length()/2) {
            return;
        }

        if(index != fixIndex) {
            char[] chars = s.toCharArray();
            swap(fixIndex, index, chars);
            swap(s.length() -fixIndex-1, s.length() -index -1, chars);
            String result = String.valueOf(chars);
            if(!result.equals(actualString)) {
                palindromes.add(result);
            }
        }
        nextGreaterPalindromeBruteForce(s, fixIndex, index+1, palindromes, actualString);
    }

    public static void swap(int i, int j, char[] chars){
        char temp = chars[i];
        chars[i] = chars[j];
        chars[j] = temp;
    }

    public static void main(String[] args) {
        String input ="123321";
        List<String> palindromes = new ArrayList<>();
        for(int i=0; i < input.length()/2; i++ ) {
            char[] chars = input.toCharArray();
            swap(i,0, chars);
            swap(input.length()-i-1, input.length()-1, chars);
            nextGreaterPalindromeBruteForce(String.valueOf(chars), i, 0, palindromes, input);
        }
        System.out.println(palindromes);
    }
}
