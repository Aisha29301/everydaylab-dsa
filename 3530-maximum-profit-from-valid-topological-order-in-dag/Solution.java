import java.util.*;
class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {
        // need[i] = nodes that must come before node i
        int[] need = new int[n];
        for (int[] e : edges) need[e[1]] |= 1 << e[0];

        // dp[mask] = best profit when exactly these nodes are done
        int[] dp = new int[1 << n];
        Arrays.fill(dp, -1);
        dp[0] = 0;

        for (int mask = 0; mask < (1 << n); mask++) {
            if (dp[mask] == -1) continue;               // not possible
            int pos = Integer.bitCount(mask) + 1;       // next position
            for (int i = 0; i < n; i++) {
                if ((mask & (1 << i)) != 0) continue;           // already done
                if ((mask & need[i]) != need[i]) continue;      // still locked
                int next = mask | (1 << i);
                dp[next] = Math.max(dp[next], dp[mask] + score[i] * pos);
            }
        }
        return dp[(1 << n) - 1];
    }
}
