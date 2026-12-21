import java.util.*;
class Solution {
    public boolean possiblyEquals(String s1, String s2) {
        int n = s1.length();
        int m = s2.length();
        Set<Long> visited = new HashSet<>();
        return dfs(s1, s2, 0, 0, 0, visited);
    }
    private boolean dfs(String s1, String s2, int i, int j, int diff, Set<Long> visited) {
        int n = s1.length();
        int m = s2.length();
        if (i == n && j == m) {
            return diff == 0;
        }
        long key = (((long) i) << 40) | (((long) j) << 24) | ((long) (diff + 2000));
        if (!visited.add(key)) {
            return false;
        }
        if (i < n && Character.isDigit(s1.charAt(i))) {
            int num = 0;
            for (int k = i; k < n && k < i + 3 && Character.isDigit(s1.charAt(k)); k++) {
                num = num * 10 + (s1.charAt(k) - '0');
                if (dfs(s1, s2, k + 1, j, diff + num, visited)) {
                    return true;
                }
            }
            return false;
        }
        if (j < m && Character.isDigit(s2.charAt(j))) {
            int num = 0;
            for (int k = j; k < m && k < j + 3 && Character.isDigit(s2.charAt(k)); k++) {
                num = num * 10 + (s2.charAt(k) - '0');
                if (dfs(s1, s2, i, k + 1, diff - num, visited)) {
                    return true;
                }
            }
            return false;
        }
        if (diff > 0) {
            if (j < m) {
                return dfs(s1, s2, i, j + 1, diff - 1, visited);
            }
            return false;
        }
        if (diff < 0) {
            if (i < n) {
                return dfs(s1, s2, i + 1, j, diff + 1, visited);
            }
            return false;
        }

        if (i < n && j < m && s1.charAt(i) == s2.charAt(j)) {
            return dfs(s1, s2, i + 1, j + 1, 0, visited);
        }
        return false;
    }
}