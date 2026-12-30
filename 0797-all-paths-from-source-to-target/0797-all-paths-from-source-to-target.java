class Solution {
    public List<List<Integer>> allPathsSourceTarget(int[][] graph) {
        List<List<Integer>> ans = new ArrayList<>();
        dfs(graph, 0, graph.length - 1, new ArrayList<>(), ans);
        return ans;
    }

    private void dfs(int[][] graph, int src, int dest, List<Integer> path, List<List<Integer>> ans) {
        path.add(src);
        if (src == dest) {
            ans.add(new ArrayList<>(path));
        } else {
            for (int next : graph[src]) {
                dfs(graph, next, dest, path, ans);
            }
        }
        path.remove(path.size() - 1);
    }
}