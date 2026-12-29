import java.util.Arrays;
class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {
        int[] need = new int[n];
        for (int[] edge : edges) {
            need[edge[1]] |= (1 << edge[0]);
        }
        int totalMasks = 1 << n;
        int[] dp = new int[totalMasks];
        Arrays.fill(dp, -1);
        dp[0] = 0;
        for (int mask = 0; mask < totalMasks; mask++) {
            if (dp[mask] == -1) {
                continue;
            }
            int pos = Integer.bitCount(mask) + 1;
            for (int i = 0; i < n; i++) {
                if ((mask & (1 << i)) == 0 && (mask & need[i]) == need[i]) {
                    int nextMask = mask | (1 << i);
                    int nextProfit = dp[mask] + score[i] * pos;
                    if (nextProfit > dp[nextMask]) {
                        dp[nextMask] = nextProfit;
                    }
                }
            }
        }
        return dp[totalMasks - 1];
    }
}