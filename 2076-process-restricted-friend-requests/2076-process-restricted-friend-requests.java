class Solution {
    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
        int[] parent = new int[n];
        boolean[] result = new boolean[requests.length];
        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }
        for (int i = 0; i < requests.length; i++) {
            int u = find(parent, requests[i][0]);
            int v = find(parent, requests[i][1]);
            if (u == v) {
                result[i] = true;
                continue;
            }
            boolean valid = true;
            for (int[] restriction : restrictions) {
                int x = find(parent, restriction[0]);
                int y = find(parent, restriction[1]);
                if ((x == u && y == v) || (x == v && y == u)) {
                    valid = false;
                    break;
                }
            }
            if (valid) {
                parent[u] = v;
                result[i] = true;
            }
        }
        return result;
    }
    private int find(int[] parent, int x) {
        if (parent[x] != x) {
            parent[x] = find(parent, parent[x]);
        }
        return parent[x];
    }
}