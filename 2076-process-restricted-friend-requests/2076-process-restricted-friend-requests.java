class Solution {
    private static class UnionFind {
        private final int[] parent;
        private final int[] size;
        UnionFind(int n) {
            parent = new int[n];
            size = new int[n];
            for (int i = 0; i < n; i++) {
                parent[i] = i;
                size[i] = 1;
            }
        }
        int find(int x) {
            if (parent[x] != x) {
                parent[x] = find(parent[x]);
            }
            return parent[x];
        }
        boolean union(int x, int y) {
            int rootX = find(x);
            int rootY = find(y);
            if (rootX == rootY) {
                return false;
            }
            if (size[rootX] < size[rootY]) {
                int temp = rootX;
                rootX = rootY;
                rootY = temp;
            }
            parent[rootY] = rootX;
            size[rootX] += size[rootY];
            return true;
        }
    }
    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
        UnionFind uf = new UnionFind(n);
        boolean[] result = new boolean[requests.length];
        for (int i = 0; i < requests.length; i++) {
            int rootU = uf.find(requests[i][0]);
            int rootV = uf.find(requests[i][1]);
            if (rootU == rootV) {
                result[i] = true;
                continue;
            }
            boolean allowed = true;
            for (int[] restriction : restrictions) {
                int rootX = uf.find(restriction[0]);
                int rootY = uf.find(restriction[1]);
                if ((rootU == rootX && rootV == rootY) || (rootU == rootY && rootV == rootX)) {
                    allowed = false;
                    break;
                }
            }
            if (allowed) {
                uf.union(rootU, rootV);
                result[i] = true;
            } else {
                result[i] = false;
            }
        }
        return result;
    }
}