package org.allincodec.java.stack;

import java.util.Stack;

/**
 * Basic Calculator (Expression Evaluation with Parentheses)
 *
 * <h2>Problem Statement</h2>
 * Given a tokenized arithmetic expression containing non-negative integers, the
 * operators +, -, *, /, and parentheses, evaluate the expression and return the
 * result. A stack is used to handle nested parenthesized sub-expressions.
 * <p>
 * Note: this file currently holds a work-in-progress implementation (the main
 * calculate method is commented out).
 *
 * <h3>Example</h3>
 * <pre>
 * ( 8 + 100 ) + ( 13 - 8 - ( 2 + 1 ) ) -> 110
 * </pre>
 */
public class BasicCalculator {


    // brackets, operator, numbers

    public static void main(String[] args) {
        String[] expression =  { "(", "8", "+", "100",")", "+", "(", "13", "-", "8", "-", "(", "2", "+", "1", ")" , ")" };
//        calculate(expression);
    }

//    public static int calculate(String[] s) {
//
//        Stack<String> st = new Stack<>();
//        for( int i = 0; i < s.length; i++) {
//            String val = s[i];
//            if (val.equals("(")) {
//                int j = i+1;
//                while(!s[j].equals(")")) {}
//            } else {
//                st.add(val);
//            }
//        }
//    }


    private static int simpleCalculation(String ops, int sum, String ch) {

        return switch (ops) {
            case "-" -> sum - Integer.parseInt(ch);
            case "*" -> sum * Integer.parseInt(String.valueOf(ch));
            case "/" -> sum / Integer.parseInt(String.valueOf(ch));
            default -> sum + Integer.parseInt(ch);
        };

    }

    private static boolean isOperator(String ch) {
        return ch.equals("+") || ch.equals("-") || ch.equals("*") || ch.equals("/");
    }
}
