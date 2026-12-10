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
        Queue<int[]> queue = new LinkedList<>();

        queue.add(new int[]{0,-1});

        while(!queue.isEmpty()){

            int[] popped = queue.poll();

            int u = popped[0];
            int parent = popped[1];
            visited[u]=true;

            for(int v : adj.get(u)){

                if(!visited[v]){
                    queue.add(new int[]{v,u});
                }
                else{
                    if(parent!=v){
                    return false;
                    }
                }
            }
        }


        for(int i = 0; i < V; i++){
            if(!visited[i]){
                return false;
            }
        }

        return true;
    }
}
