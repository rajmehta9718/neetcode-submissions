class Solution {
    public int maxAreaOfIsland(int[][] grid) {
        int maxArea = 0;
        boolean[][] visited = new boolean[grid.length][grid[0].length];
        for(int i = 0; i < grid.length; i++){
            for(int j = 0; j < grid[0].length; j++){
                if(grid[i][j]==1 && !visited[i][j]){
                    int count = solve(i,j,grid,visited);
                    maxArea = Math.max(count,maxArea);
                }
            }
        }
        return maxArea;       
    }

    private int solve(int i, int j, int[][] grid, boolean[][] visited){
        if(i<0 || j<0 || i>=grid.length || j>=grid[0].length || visited[i][j] || grid[i][j]==0){
            return 0;
        }
        visited[i][j]=true;
        int res = 1;
        res+=solve(i+1,j,grid,visited);
        res+=solve(i-1,j,grid,visited);
        res+=solve(i,j-1,grid,visited);
        res+=solve(i,j+1,grid,visited);
        return res;
    }
}
