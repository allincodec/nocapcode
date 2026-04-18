package org.allincodec.java.arrays;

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
