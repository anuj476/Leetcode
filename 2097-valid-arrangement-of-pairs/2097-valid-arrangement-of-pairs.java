class Solution {
    public int[][] validArrangement(int[][] pairs) {
        Map<Integer, Deque<Integer>> adj = new HashMap<>();
        Map<Integer, Integer> outDegree = new HashMap<>();
        Map<Integer, Integer> inDegree = new HashMap<>();

        for (int[] pair : pairs) {
            int u = pair[0];
            int v = pair[1];
            adj.computeIfAbsent(u, k -> new ArrayDeque<>()).add(v);
            outDegree.put(u, outDegree.getOrDefault(u, 0) + 1);
            inDegree.put(v, inDegree.getOrDefault(v, 0) + 1);
        }

        int startNode = pairs[0][0];
        for (Map.Entry<Integer, Integer> entry : outDegree.entrySet()) {
            int node = entry.getKey();
            int out = entry.getValue();
            int in = inDegree.getOrDefault(node, 0);
            if (out - in == 1) {
                startNode = node;
                break;
            }
        }

        List<Integer> nodeOrder = new ArrayList<>();
        dfs(startNode, adj, nodeOrder);
        Collections.reverse(nodeOrder);

        int[][] result = new int[pairs.length][2];
        for (int i = 1; i < nodeOrder.size(); i++) {
            result[i - 1][0] = nodeOrder.get(i - 1);
            result[i - 1][1] = nodeOrder.get(i);
        }
        return result;
    }

    private void dfs(int u, Map<Integer, Deque<Integer>> adj, List<Integer> nodeOrder) {
        Deque<Integer> neighbors = adj.get(u);
        while (neighbors != null && !neighbors.isEmpty()) {
            int v = neighbors.pollFirst();
            dfs(v, adj, nodeOrder);
        }
        nodeOrder.add(u);
    }
}