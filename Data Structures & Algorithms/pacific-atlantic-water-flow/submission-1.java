class Solution {
    public List<List<Integer>> pacificAtlantic(int[][] heights) {
        List<List<Integer>> res = new ArrayList<>();

        int[][] pacific = new int[heights.length][heights[0].length];
        int[][] atlantic = new int[heights.length][heights[0].length];

        for(int i = 0; i < heights.length; i++){
            dfs(i,0,Integer.MIN_VALUE,heights,pacific);
        }

        for(int j = 0; j < heights[0].length; j++){
            dfs(0,j,Integer.MIN_VALUE,heights,pacific);
        }

        for(int i = 0; i < heights.length; i++){
            dfs(i,heights[0].length-1,Integer.MIN_VALUE,heights,atlantic);
        }

        for(int j = 0; j < heights[0].length; j++){
            dfs(heights.length-1,j,Integer.MIN_VALUE,heights,atlantic);
        }

        for(int i = 0; i < heights.length; i++){
            for(int j = 0; j < heights[0].length; j++){
                if(pacific[i][j] == 1 && atlantic[i][j]==1){
                    List<Integer> list = new ArrayList<>();
                    list.add(i);
                    list.add(j);
                    res.add(list);
                }
            }
        }

        return res;


    }

    public void dfs(int i, int j, int prev, int[][] heights, int[][] waterbody){
        if(i<0 || j<0 || i>=heights.length || j>=heights[0].length || waterbody[i][j] == 1 || heights[i][j]<prev){
            return;
        }

        prev = heights[i][j];
        waterbody[i][j] = 1;
        dfs(i+1,j,prev,heights,waterbody);
        dfs(i-1,j,prev,heights,waterbody);
        dfs(i,j+1,prev,heights,waterbody);
        dfs(i,j-1,prev,heights,waterbody);

    }
}


