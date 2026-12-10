class Solution {
    int maxArea = 0;
    int area = 0;
    public int maxAreaOfIsland(int[][] grid) {
      
        for(int i = 0; i < grid.length; i++){
            for(int j = 0; j < grid[0].length; j++){
                if(grid[i][j]==1){
                    area = 0;
                    dfs(i,j,grid);
                    maxArea = Math.max(area,maxArea);
                }
            }
        }
        return maxArea;
    }

    public void dfs(int i, int j, int[][] grid){
        if(i<0 || j<0 || i>=grid.length || j>=grid[0].length || grid[i][j]==0)return;
        grid[i][j]=0;
        area++;
        dfs(i,j+1,grid);
        dfs(i,j-1,grid);
       dfs(i+1,j,grid);
       dfs(i-1,j,grid);
    }
}
