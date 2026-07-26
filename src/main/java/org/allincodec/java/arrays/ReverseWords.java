package org.allincodec.java.arrays;

/**
 * Reverse Each Word in a Sentence
 *
 * <h2>Problem Statement</h2>
 * Given a string, reverse the characters of a single word in place, and separately,
 * given a sentence made of space-separated words, reverse the characters within each
 * word while keeping the words in their original order.
 *
 * <h3>Example</h3>
 * <pre>
 * "The smart" -> "ehT trams"
 * </pre>
 */
public class ReverseWords {

    public static String reverseWord(String s) {
        char[] characters = s.toCharArray();

        int j = s.length()-1;
        int i= 0;
        while(i <=j) {
            char temp =characters[i];
            characters[i] = s.charAt(j);
            characters[j]= temp;
            i++;
            j--;
        }

        return new String(characters);
    }

    public static String reverseWordsOfSentence(String s) {

        char[] characters = s.toCharArray();
        int i=0;
        int start = 0;
       String result= "";
        while(i < characters.length) {
            if(characters[i] == ' ') {
                result += reverseWord(s.substring(start,i));
                result+=" ";
                start = i+1;
            }
            i++;
        }

        return result;
    }

    public static void main(String[] args) {
        String reverseResult = reverseWord(" The       smart  ");
        System.out.println(reverseResult);
        System.out.println(reverseWordsOfSentence(reverseResult));


    }
}
