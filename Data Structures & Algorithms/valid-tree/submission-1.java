

class Solution {

    public boolean dfsCycle(int u, List<List<Integer>> adj,boolean[] visited, int parent){
        visited[u]=true;
        for(int v : adj.get(u)){
            if(!visited[v])dfsCycle(v,adj,visited,u);
            else{
                if(v!=parent)return true;
            }
        }
        return false;
    }

    public boolean validTree(int n, int[][] edges) {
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
        if(dfsCycle(0,adj,visited,-1))return false;
        for(int u = 0; u < n; u++){
            if(!visited[u])return false;
        }

        return true;
    }
}
