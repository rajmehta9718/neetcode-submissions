class Solution {
    public int orangesRotting(int[][] grid) {
        Queue<int[]> queue = new LinkedList<>();

        for(int i = 0; i < grid.length; i++){
            for(int j = 0; j < grid[0].length; j++){
                if(grid[i][j]==2){
                    queue.add(new int[]{i,j,0});
                }
            }
        }

        int maxDist = 0;
        int[][] dirs = {{0,1},{0,-1},{1,0},{-1,0}};
        while(!queue.isEmpty()){
            int[] popped = queue.poll();

            maxDist = Math.max(popped[2],maxDist);
            for(int[] dir : dirs){
                int newrow = popped[0] + dir[0];
                int newcol = popped[1] + dir[1];

                if(newrow < 0 || newcol < 0 || newrow >= grid.length || newcol >= grid[0].length || grid[newrow][newcol]==2 || grid[newrow][newcol]==0){
                    continue;
                }

                queue.add(new int[]{newrow,newcol,popped[2]+1});
                grid[newrow][newcol]=2;
            }

        }

        for(int i = 0; i < grid.length; i++){
            for(int j = 0; j < grid[0].length; j++){
                if(grid[i][j]==1){
                    return -1;
                }
            }
        }

        return maxDist;
    }
}
