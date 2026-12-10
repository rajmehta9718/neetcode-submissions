class Solution {

    public int find(int element, int[] parent){
        if(parent[element]==element)return element;
        return parent[element]=find(parent[element],parent);    
    }

    public int[] findRedundantConnection(int[][] edges) {
        int n = edges.length;

        int[] parent = new int[n+1];

        for(int i = 1; i < parent.length; i++){
            parent[i]=i;
        }
        int[] rank = new int[n+1];

        for(int[] edge : edges){

            int elementA = edge[0];
            int elementB = edge[1];

            int parentA = find(elementA,parent);
            int parentB = find(elementB,parent);

            if(parentA==parentB){
                return new int[]{elementA,elementB};
            }

            if(rank[parentA]==rank[parentB]){
                parent[parentB] = parentA;
                rank[parentA]++;
            }
            else if(rank[parentA]<rank[parentB]){
                parent[parentA]=parentB;
            }
            else parent[parentB] = parentA;
        }

        return new int[]{-1,-1};
    }
}
