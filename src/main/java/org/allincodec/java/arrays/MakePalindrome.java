package org.allincodec.java.arrays;

public class MakePalindrome {


    public static int minMoveToMakePalindrome(String s) {

        int i =0 ;
        int moves = 0;
        int j = s.length() -1;
        char[] chars = s.toCharArray();
        while(i<=j) {
            char leftChar = chars[i];
            char rightChar = chars[j];
            if (leftChar == rightChar) {
                i++;
                j--;
            } else {
                for(int k=i+1; k <=j; k++) {
                    if(chars[k] != leftChar) {
                        continue;
                    }
                    moves += swapAdjacents(chars, k, j);
                    break;
                }
                i++;
                j--;
            }
        }
        return moves;
    }

    private static int swapAdjacents(char[] chars, int k, int j) {
        int moves = 0;
        while(k<j) {
            char temp = chars[k];
            chars[k] =chars[k+1];
            chars[k+1] = temp;
            moves++;
            k++;
        }
        return moves;
    }

    public static void main(String[] args) {
        String s = "arcacer";
        minMoveToMakePalindrome(s);

    }
}
