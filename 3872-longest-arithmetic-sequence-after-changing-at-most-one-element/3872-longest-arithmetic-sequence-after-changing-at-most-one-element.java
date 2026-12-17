class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;
        if (n <= 2) {
            return n;
        }
        int[] left = new int[n];
        int[] right = new int[n];
        left[0] = 1;
        right[n - 1] = 1;
        int ans = 2;
        for (int i = 1; i < n; i++) {
            if (i >= 2 && nums[i] - nums[i - 1] == nums[i - 1] - nums[i - 2]) {
                left[i] = left[i - 1] + 1;
            } else {
                left[i] = 2;
            }
            ans = Math.max(ans, left[i]);
        }
        for (int i = n - 2; i >= 0; i--) {
            if (i + 2 < n && nums[i + 1] - nums[i] == nums[i + 2] - nums[i + 1]) {
                right[i] = right[i + 1] + 1;
            } else {
                right[i] = 2;
            }
            ans = Math.max(ans, right[i]);
        }
        for (int i = 0; i < n; i++) {
            if (i > 0) {
                ans = Math.max(ans, left[i - 1] + 1);
            }
            if (i + 1 < n) {
                ans = Math.max(ans, right[i + 1] + 1);
            }
            if (i > 0 && i + 1 < n) {
                long diff = (long) nums[i + 1] - nums[i - 1];
                if (diff % 2 == 0) {
                    long step = diff / 2;
                    long leftStep = (i >= 2) ? (long) nums[i - 1] - nums[i - 2] : step;
                    long rightStep = (i + 2 < n) ? (long) nums[i + 2] - nums[i + 1] : step;
                    int leftLen = (i >= 2 && leftStep == step) ? left[i - 1] : 1;
                    int rightLen = (i + 2 < n && rightStep == step) ? right[i + 1] : 1;
                    ans = Math.max(ans, leftLen + rightLen + 1);
                }
            }
        }
        return Math.min(ans, n);
    }
}