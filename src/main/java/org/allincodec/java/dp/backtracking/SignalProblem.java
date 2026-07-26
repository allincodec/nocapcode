package org.allincodec.java.dp.backtracking;

import java.util.ArrayList;
import java.util.List;

/**
 * Count Valid Signal Sequences (No Two Adjacent ON)
 *
 * <h2>Problem Statement</h2>
 * Given N signal positions, where each signal can be ON or OFF but no two adjacent
 * signals may both be ON, count the number of valid ON/OFF sequences of length N.
 * Solved with recursion that tracks the previous choice to enforce the adjacency
 * constraint.
 *
 * <h3>Example</h3>
 * <pre>
 * N = 4 -> count of valid ON/OFF sequences with no two adjacent ONs
 * </pre>
 */
public class SignalProblem {

    // signals are always ON/OFF, we cannot have two adjacent ON
    public int nowSignal(int index, String lastChoice, int N) {
        if(index > N-1) {
            return 1;
        }
        int ans = 0;

        ans+=nowSignal( index + 1, "OFF", N);
        if(!lastChoice.equals("ON")) {
            ans += nowSignal(index + 1, "ON", N);
        }

        return ans;
    }

    public static void main(String[] args) {
      SignalProblem sp = new SignalProblem();
        System.out.println(sp.nowSignal(0, "", 4));
    }
}
