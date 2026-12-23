class Solution {
    public long appealSum(String s) {
        int[] last = new int[26];
        for (int i = 0; i < 26; i++) {
            last[i] = -1;
        }
        long ans = 0;
        long cur = 0;
        for (int i = 0; i < s.length(); i++) {
            int c = s.charAt(i) - 'a';
            cur += i - last[c];
            ans += cur;
            last[c] = i;
        }
        return ans;
    }
}