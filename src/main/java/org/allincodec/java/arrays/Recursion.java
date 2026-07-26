package org.allincodec.java.arrays;

/**
 * Palindrome Check via Recursion
 *
 * <h2>Problem Statement</h2>
 * Given a string, determine whether it is a palindrome using recursion instead of
 * iteration: compare the characters at the two ends and recurse inward until the
 * pointers cross or a mismatch is found.
 */
public class Recursion {

    /**
     * Stack
     * return true isPalindrome("nitin", 3, 1)
     * isPalindrome("nitin", 2, 2)  ==> true
     * isPalindrome("nitin", 1, 3) == true
     * isPalindrome("nitin", 0, 4) == true
     *
     *
     */

    public static  boolean isPalindrome(String input, int i, int j) {
        if(i > j ) {
            return true;
        }
        if(input.charAt(i) != input.charAt(j)) {
            return false;
        }
        return isPalindrome(input,++i,--j);
    }







    public static void main(String[] args) {
        String s = "nitisn";
        boolean result = isPalindrome(s, 0, s.length()-1);
        System.out.println(result);

    }


}
