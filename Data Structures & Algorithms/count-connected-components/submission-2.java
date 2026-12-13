class Solution {
    public int countComponents(int n, int[][] edges) {
        // build graph
        List<List<Integer>> graph = new ArrayList<>();
        for(int i = 0; i < n ; i++) {
            graph.add(new ArrayList<>());
        }

        for(int[] edge: edges) {
            graph.get(edge[0]).add(edge[1]);
            graph.get(edge[1]).add(edge[0]);
        }

        // dfs on 0 to n-1 nodes
        Set<Integer> seen = new HashSet<>();

        int res = 0;
        for(int i = 0; i < n; i++) {
            if(!seen.contains(i)) {
                dfs(i, graph, seen);
                res++;
            }
        }

        return res;
    }

    void dfs(int i, List<List<Integer>> graph, Set seen) {

        seen.add(i);
        for(int n: graph.get(i)) {
            if(!seen.contains(n)) {
                // seen.add(n);
                dfs(n, graph, seen);
            }
        }
    }
}
