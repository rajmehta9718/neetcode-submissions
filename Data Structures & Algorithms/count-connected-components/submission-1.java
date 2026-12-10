class Solution {

    public void dfs(int u, List<List<Integer>> adj,boolean[] visited){
        visited[u]=true;
        for(int v : adj.get(u)){
            if(!visited[v])dfs(v,adj,visited);
        }
    }

    public int countComponents(int n, int[][] edges) {
        List<List<Integer>> adj = new ArrayList<>();
        int i = 0;
        while (i < n) {
            adj.add(new ArrayList<>());
            i++;
        }

        for (int[] edge : edges) {
            adj.get(edge[0]).add(edge[1]);
            adj.get(edge[1]).add(edge[0]);
        }

        boolean[] visited = new boolean[n];
        int res = 0;
        for(int u = 0; u < n; u++){
            if(!visited[u]){
                dfs(u,adj,visited);
                res++;
            }
        }

        return res;
    }
}
