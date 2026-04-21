package org.allincodec.java.bitsmanipulation;

/**
 * Find the maximum AND value achievable by selecting exactly 4 elements from the array.
 * Approach: Greedily build the answer bit by bit from MSB to LSB — at each bit, tentatively
 * set it and check if at least 4 elements share the current prefix; keep the bit only if they do.
 * Time: O(32 * n), Space: O(1)
 */
public class MaxSatisfication {

    public int maxSatisfaction(int[] A) {
        int ans = 0;
        // check for every  ith bit we have 1 or not
        for(int i=31; i >= 0; i--) {
            int count1s = 0;
            //retain the 1's which are already checked
            int prefixWith1s = ans | (1 << i);
            for(int j=0; j < A.length; j++) {
                // checking same prefixes
                if((A[j] & prefixWith1s) == prefixWith1s) {
                    count1s+=1;
                }
            }
            if(count1s >= 4) {
                ans = prefixWith1s;
            }
        }
        return ans;
    }

    public static void main(String[] args) {
        MaxSatisfication m = new MaxSatisfication();
        System.out.println(m.maxSatisfaction(new int[] {10, 20, 15, 4, 14 }));
    }
}
