package org.allincodec.java.stack;

import java.util.Stack;

public class JavaStack {


    public static void findNextGreaterElement(int[] arr) {

        Stack<Integer> s = new Stack<>();
        int i= 0;
        while(i < arr.length) {
            if(s.isEmpty()) {
                s.push(arr[i]);
            } else {
                while (!s.isEmpty() && arr[i] > s.peek()) {
                    // empty the stack until we find a greater element
                    System.out.println("Greater Element for " + s.peek() + " is " + arr[i]);
                    s.pop();
                }
                s.push(arr[i]);
            }
            i++;
        }

    }


    public static void main(String[] args) {
        Stack<Integer> stack = new Stack<>();
        stack.push(1);
        stack.push(2);
        stack.push(3);
        System.out.println("Stack after pushing elements: " + stack);



        int[] arr = {6, 4, 3, 9, 1, 8, 11};
        findNextGreaterElement(arr);


    }
}
