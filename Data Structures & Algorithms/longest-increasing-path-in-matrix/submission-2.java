class Solution {
    public int longestIncreasingPath(int[][] matrix) {
        int m = matrix.length, n = matrix[0].length;
        int max = 0;
        boolean[][] visited = new boolean[m][n];
        int[][] dp = new int[m][n];
        for(int[] arr : dp)Arrays.fill(arr,-1);
        for(int i = 0; i < m; i++){
            for(int j = 0; j < n; j++){
                max = Math.max(max, solve(i,j,matrix,m,n,visited,Integer.MIN_VALUE,dp));
            }
        }

        return max;
    }

    private int solve(int i, int j, int[][] matrix, int m, int n, boolean[][] visited ,int prev,int[][] dp){
        if(i<0 || i>=m || j<0 || j>=n || visited[i][j]==true || matrix[i][j]<=prev){
            return 0;
        }

        if(dp[i][j]!=-1)return dp[i][j];
        visited[i][j]=true;
        int right = 1 + solve(i,j+1,matrix,m,n,visited,matrix[i][j],dp);
        int bottom = 1 + solve(i+1,j,matrix,m,n,visited,matrix[i][j],dp);
        int left = 1 + solve(i,j-1,matrix,m,n,visited,matrix[i][j],dp);
        int top = 1 + solve(i-1,j,matrix,m,n,visited,matrix[i][j],dp);
        visited[i][j]=false;
        return dp[i][j]=Math.max(Math.max(left,right),Math.max(top,bottom));
    }
}
