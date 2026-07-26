package org.allincodec.java.greedy;

import java.util.ArrayList;
import java.util.List;

/**
 * Text Justification
 *
 * <h2>Problem Statement</h2>
 * Given an array of words and a maximum line width maxWidth, format the text into
 * fully justified lines: each line (except the last) must be exactly maxWidth
 * characters, with extra spaces distributed as evenly as possible between words
 * (leftmost gaps get any extra space). The last line is left-justified with single
 * spaces and padded with trailing spaces.
 *
 * <h3>Example</h3>
 * <pre>
 * words = ["What","must","be","acknowledgment","shall","be"], maxWidth = 16
 * -> justified lines each of width 16
 * </pre>
 */
public class TextJustification {


    public void fullJustify(String[] words, int maxWidth) {

        int i =0;
        while(i < words.length) {
            int currWidth = 0;
            currWidth += words[i].length();
            int j = i + 1;

            while( j < words.length && currWidth + 1 + words[j].length() <= maxWidth) {
                currWidth += 1 + words[j].length();
                j++;
            }
            boolean isLast = (j >= words.length);
            System.out.println(buildAndJustifyLine(words, i, j, currWidth, maxWidth, isLast));
            i=j;
        }

    }

    private String buildAndJustifyLine(String[] words, int i, int j, int currWidth, int maxWidth, boolean isLast) {
        int lineWords = j - i;
        int slots = lineWords -1;

        if(isLast || slots == 0) {
            return buildLastLine(words, i, j, maxWidth);
        }

        int diff = maxWidth - currWidth + slots;
        int wordSpace = diff / slots;
        int extraSpace = diff % slots;
        StringBuilder sb = new StringBuilder();

        for(int k=i; k < j-1; k++) {
            sb.append(words[k]);
            sb.append(" ".repeat(wordSpace));
            if (extraSpace-- > 0) sb.append(' ');
        }

        sb.append(words[j-1]);
        return sb.toString();
    }

    private String buildLastLine(String[] words, int i, int j, int maxWidth) {
        StringBuilder sb = new StringBuilder();
        for(int k=i; k < j; k++) {
            sb.append(words[k]);
            sb.append(" ");
        }

        while (sb.length() < maxWidth) sb.append(" ");
        return sb.toString();
    }


    public static void main(String[] args) {
        TextJustification js = new TextJustification();
        js.fullJustify(new String[]{"What", "must", "be", "acknowledgment", "shall", "be"}, 16);
    }
}
