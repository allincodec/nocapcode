package org.allincodec.java.dp;

/**
 * Climbing Staircase - Count Ways to Reach the Top
 *
 * <h2>Problem Statement</h2>
 * Given a staircase with n steps, and the ability to climb either 1 or 2 steps at a
 * time, count the number of distinct ways to reach the nth step. This is the classic
 * Fibonacci-pattern DP problem.
 * <p>
 * Optimal substructure: optimal solution to actual can be constructed from optimal solutions of its subproblems.
 * Overlapping subproblems: same subproblems are solved multiple times.
 * State transition: solution to a problem can be expressed as a function of solutions to smaller problems.
 *
 * <h3>Example</h3>
 * <pre>
 * n = 3 -> 3 ways: (1,1,1), (1,2), (2,1)
 * </pre>
 */
public class Staircase {

    public int numberOfWaysToReachNthStep(int n) {
        // here for each step, number of ways depends on the number of ways to reach the previous step and the step before that
        // n  =0 -> 1 way (do nothing)
        // n = 1 -> 1 way (take 1 step)
        int[] dp = new int[n+1];
        dp[0] =0;
        dp[1] = 1;
        dp[2] = 2;

        for(int i=3; i <=n; i++) {
            dp[i]= dp[i-2] + dp[i-1];
        }
        return dp[n];
    }

    public static void main(String[] args) {
        Staircase s = new Staircase();
        System.out.println(s.numberOfWaysToReachNthStep(101));
    }
}
