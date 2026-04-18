package org.allincodec.java.arrays;

import javax.xml.stream.events.Characters;

public class Abbreviation {


    public static boolean isAbbreviation(String abr, String word) {
        char[] chars = abr.toCharArray();
        String str = "";
        for(int i=0; i < chars.length; i++) {
            char ch = chars[i];
            if(Character.isDigit(ch)) {
                int digit = Character.getNumericValue(ch);
                String wordWithLengthProvidedAtIndex = wordsFromActualStringWithProvidedLength(word, digit+i, i);
                str += wordWithLengthProvidedAtIndex;
            } else {
                 str += String.valueOf(ch);
            }
        }


       return word.equals(str);
    }

    public static String wordsFromActualStringWithProvidedLength(String word, int digit, int index) {
        if(digit <= 0) {
            return "";
         } else if(digit > word.length()) {
            return "";
        }

        String ans="";
       while(index < digit) {
           ans += word.charAt(index);
           index++;
       }
       return ans;
    }

    public static void main(String[] args) {
        String input = "innovation";
        String abr = "in5ion";

        System.out.println(isAbbreviation(abr, input));
    }
}
