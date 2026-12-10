class Solution {
    public int countComponents(int V, int[][] edges) {
        List<List<Integer>> adj = new ArrayList<>();

        for(int i = 0; i < V; i++){
            adj.add(new ArrayList<>());
        }

        for(int[] edge : edges){
            adj.get(edge[0]).add(edge[1]);
            adj.get(edge[1]).add(edge[0]);
        }

        boolean[] visited = new boolean[V];
        int comps = 0;
        for(int u = 0; u < V; u++){
            if(!visited[u]){
               comps++;
               bfs(u,visited,adj);
            }
        }

        return comps;
    }

    public void bfs(int node, boolean[] visited, List<List<Integer>> adj){
        Queue<Integer> queue = new LinkedList<>();

        queue.add(node);

        while(!queue.isEmpty()){

            int u = queue.poll();
            visited[u]=true;

            for(int v : adj.get(u)){
                if(!visited[v]){
                    queue.add(v);
                }
            }
        }
    }

}
