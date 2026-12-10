class Solution {
    public boolean validTree(int V, int[][] edges) {
        List<List<Integer>> adj = new ArrayList<>();

        for(int i = 0; i < V; i++){
            adj.add(new ArrayList<>());
        }

        for(int[] edge : edges){
            adj.get(edge[0]).add(edge[1]);
            adj.get(edge[1]).add(edge[0]);
        }

        boolean[] visited = new boolean[V];
        
        if(dfs(0,visited,adj,-1)){
                    return false;
        }
            
        for(int i = 0; i < V; i++){
            if(!visited[i]){
                return false;
            }
        }

        return true;
    }


    private boolean dfs(int u, boolean[] visited, List<List<Integer>> adj, int parent){
        visited[u]=true;
        for(int v : adj.get(u)){
            if(!visited[v]){
                if(dfs(v,visited,adj,u)){
                    return true;
                }
            }
            else{
                if(parent!=v){
                    return true;
                }
            }
        }

        return false;
    }
}
