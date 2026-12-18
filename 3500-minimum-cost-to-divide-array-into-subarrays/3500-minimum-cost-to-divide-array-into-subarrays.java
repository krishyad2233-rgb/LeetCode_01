class Solution {
    public long minimumCost(int[] nums, int[] cost, int k) {
        int n = nums.length;
        long[] preNums = new long[n + 1];
        long[] preCost = new long[n + 1];
        for (int i = 0; i < n; i++) {
            preNums[i + 1] = preNums[i] + nums[i];
            preCost[i + 1] = preCost[i] + cost[i];
        }
        long[] dp = new long[n + 1];
        for (int i = 1; i <= n; i++) {
            dp[i] = Long.MAX_VALUE;
        }
        for (int r = 1; r <= n; r++) {
            for (int l = 0; l < r; l++) {
                long subarrayCost = preNums[r] * (preCost[r] - preCost[l])
                                  + k * (preCost[n] - preCost[l]);
                dp[r] = Math.min(dp[r], dp[l] + subarrayCost);
            }
        }
        return dp[n];
    }
}