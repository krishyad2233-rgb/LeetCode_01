class Solution {
    public int longestSubarray(int[] nums) {
        int n = nums.length;
        if (n <= 2) {
            return n;
        }
        int[] pref = new int[n];
        pref[0] = 1;
        int ans = 1;
        for (int i = 1; i < n; i++) {
            if (nums[i - 1] <= nums[i]) {
                pref[i] = pref[i - 1] + 1;
            } else {
                pref[i] = 1;
            }
            ans = Math.max(ans, pref[i]);
        }
        int[] suff = new int[n];
        suff[n - 1] = 1;
        ans = Math.max(ans, suff[n - 1]);
        for (int i = n - 2; i >= 0; i--) {
            if (nums[i] <= nums[i + 1]) {
                suff[i] = suff[i + 1] + 1;
            } else {
                suff[i] = 1;
            }
            ans = Math.max(ans, suff[i]);
        }
        for (int i = 0; i < n; i++) {
            int leftLen = (i > 0) ? pref[i - 1] : 0;
            int rightLen = (i + 1 < n) ? suff[i + 1] : 0;
            ans = Math.max(ans, leftLen + 1);
            ans = Math.max(ans, rightLen + 1);
            if (i > 0 && i + 1 < n && nums[i - 1] <= nums[i + 1]) {
                ans = Math.max(ans, leftLen + 1 + rightLen);
            }
        }
        return ans;
    }
}