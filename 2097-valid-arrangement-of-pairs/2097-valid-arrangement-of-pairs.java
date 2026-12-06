class Solution {
    public int[][] validArrangement(int[][] pairs) {
        Map<Integer, Deque<Integer>> map = new HashMap<>();
        Map<Integer, Integer> in = new HashMap<>();
        Map<Integer, Integer> out = new HashMap<>();
        for (int[] p : pairs) {
            map.computeIfAbsent(p[0], k -> new ArrayDeque<>()).add(p[1]);
            out.put(p[0], out.getOrDefault(p[0], 0) + 1);
            in.put(p[1], in.getOrDefault(p[1], 0) + 1);
        }
        int start = pairs[0][0];
        for (int node : out.keySet()) {
            if (out.get(node) - in.getOrDefault(node, 0) == 1) {
                start = node;
                break;
            }
        }
        List<Integer> path = new ArrayList<>();
        Stack<Integer> stack = new Stack<>();
        stack.push(start);
        while (!stack.isEmpty()) {
            int node = stack.peek();
            if (map.containsKey(node) && !map.get(node).isEmpty()) {
                stack.push(map.get(node).poll());
            } else {
                path.add(stack.pop());
            }
        }
        int n = pairs.length;
        int[][] ans = new int[n][2];
        for (int i = 0; i < n; i++) {
            ans[i][0] = path.get(n - i);
            ans[i][1] = path.get(n - i - 1);
        }
        return ans;
    }
}