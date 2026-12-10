class Solution {
    public List<List<Integer>> pacificAtlantic(int[][] heights) {

        int[][] pacific = new int[heights.length][heights[0].length];
        int[][] atlantic = new int[heights.length][heights[0].length];


        for(int[] row : pacific)Arrays.fill(row,-1);
        for(int[] row : atlantic)Arrays.fill(row,-1);

        for(int i = 0; i < heights.length; i++){
            for(int j = 0; j < heights[0].length; j++){
                if(i==0 || j==0)pacific[i][j]=1;
                if(i==heights.length-1 || j==heights[0].length-1)atlantic[i][j]=1;
            }
        }

        for(int i = 0; i < heights.length; i++){
            for(int j = 0; j < heights[0].length; j++){
                if(pacific[i][j]==-1)pacific[i][j] = dfsP(i,j,heights,pacific,Integer.MAX_VALUE);
                if(atlantic[i][j]==-1)atlantic[i][j] = dfsA(i,j,heights,atlantic,Integer.MAX_VALUE);
            }
        }

        List<List<Integer>> res = new ArrayList<>();
        for(int i = 0; i < heights.length; i++){
            for(int j = 0; j < heights[0].length; j++){
                if(pacific[i][j]==1 && atlantic[i][j]==1){
                    List<Integer> qualified = new ArrayList<>();
                    qualified.add(i);
                    qualified.add(j);
                    res.add(new ArrayList<>(qualified));
                }
            }
        }
        return res;
    }

    public int dfsP(int i, int j, int[][] heights, int[][] pacific, int prevP){
        if(i<0 || j<0 || i>=heights.length || j>=heights[0].length || heights[i][j]>prevP || pacific[i][j]==0)return -1;
        if(pacific[i][j]==1)return 1;
        pacific[i][j]=0;
        int left = dfsP(i,j-1,heights,pacific,heights[i][j]);
        int right = dfsP(i,j+1,heights,pacific,heights[i][j]);
        int up = dfsP(i-1,j,heights,pacific,heights[i][j]);
        int down = dfsP(i+1,j,heights,pacific,heights[i][j]);
        return pacific[i][j]= (left==1 || right==1 || up==1 || down==1) ? 1 : -1;
    }

    public int dfsA(int i, int j, int[][] heights, int[][] atlantic, int prevA){
        if(i<0 || j<0 || i>=heights.length || j>=heights[0].length || heights[i][j]>prevA || atlantic[i][j]==0)return -1;
        if(atlantic[i][j]==1)return 1;
        atlantic[i][j]=0;
        int left = dfsA(i,j-1,heights,atlantic,heights[i][j]);
        int right = dfsA(i,j+1,heights,atlantic,heights[i][j]);
        int up = dfsA(i-1,j,heights,atlantic,heights[i][j]);
        int down = dfsA(i+1,j,heights,atlantic,heights[i][j]);
        return atlantic[i][j]= (left==1 || right==1 || up==1 || down==1) ? 1 : -1;
    }



}