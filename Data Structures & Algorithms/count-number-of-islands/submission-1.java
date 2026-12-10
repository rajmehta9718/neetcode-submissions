class Solution {
    public int numIslands(char[][] grid) {
        int numIslands = 0;
        boolean[][] visited = new boolean[grid.length][grid[0].length];
        for(int i = 0; i < grid.length; i++){
            for(int j = 0; j < grid[0].length; j++){
                if(grid[i][j]=='1' && !visited[i][j]){
                    numIslands++;
                    solve(i,j,grid,visited);
                }
            }
        }
        return numIslands;        
    }

    private void solve(int i, int j, char[][] grid, boolean[][] visited){
        if(i<0 || j<0 || i>=grid.length || j>=grid[0].length || visited[i][j] || grid[i][j]=='0'){
            return;
        }

        visited[i][j]=true;
        solve(i+1,j,grid,visited);
        solve(i-1,j,grid,visited);
        solve(i,j-1,grid,visited);
        solve(i,j+1,grid,visited);
    }
}
