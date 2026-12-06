class Solution {
    public int countCompleteComponents(int n, int[][] edges) {
        List<Integer>[] graph = new ArrayList[n];
        for(int i = 0; i < n; i++){
            graph[i] = new ArrayList<>();
        }
        for(int[] edge : edges){
            graph[edge[0]].add(edge[1]);
            graph[edge[1]].add(edge[0]);
        }
        boolean[] visited = new boolean[n];
        int completeCount = 0;
        for(int i = 0; i < n; i++){
            if(!visited[i]){
                int[] counts = new int[2];
                dfs(i, graph, visited, counts);
                if(counts[0] * (counts[0] - 1) == counts[1]){
                    completeCount++;
                }
            }
        }
        return completeCount;
    }
    private void dfs(int u, List<Integer>[] graph, boolean[] visited, int[] counts){
        visited[u] = true;
        counts[0]++;
        counts[1] += graph[u].size();
        for(int v : graph[u]){
            if(!visited[v]){
                dfs(v, graph, visited, counts);
            }
        }
    }
}