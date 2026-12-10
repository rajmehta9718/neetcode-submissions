class Solution {

    private int find(int u, int[] parent){
        if(parent[u]==u){
            return u;
        }
        return parent[u] = find(parent[u],parent);
    }
    public int[] findRedundantConnection(int[][] edges) {
        int n = edges.length;
        int[] parent = new int[n+1];
        int[] rank = new int[n+1];
        for(int i = 0; i < parent.length; i++){
            parent[i]=i;
        }

        for(int[] edge : edges){

            int u = edge[0];
            int v = edge[1];

            int parentu = find(u,parent);
            int parentv = find(v,parent);

            if(parentu==parentv){
                return new int[]{u,v};
            }

            if(rank[parentu]>rank[parentv]){
                parent[parentv] = parentu;
                rank[parentu]++;
            }
            else if(rank[parentv] > rank[parentu]){
                parent[parentu] = parentv;
                rank[parentv]++;
            }
            else{
                parent[parentv] = parentu;
                rank[parentu]++;
            }

        }

        return new int[0];
    }
}
