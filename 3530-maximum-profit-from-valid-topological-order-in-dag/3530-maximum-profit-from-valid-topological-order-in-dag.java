
import java.util.*;

class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {
        int size = 1 << n;

        int[] pre = new int[n];

        for (int[] e : edges) {
            pre[e[1]] |= (1 << e[0]);
        }

        long[] dp = new long[size];
        Arrays.fill(dp, -1);

        dp[0] = 0;

        for (int mask = 0; mask < size; mask++) {
            if (dp[mask] == -1) continue;

            int pos = Integer.bitCount(mask) + 1;

            for (int i = 0; i < n; i++) {
                if ((mask & (1 << i)) == 0 &&
                    (mask & pre[i]) == pre[i]) {

                    int next = mask | (1 << i);

                    long profit = dp[mask] + (long) score[i] * pos;

                    dp[next] = Math.max(dp[next], profit);
                }
            }
        }

        return (int) dp[size - 1];
    }
}
