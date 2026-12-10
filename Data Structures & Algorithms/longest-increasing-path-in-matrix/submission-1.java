class Solution {
    public int longestIncreasingPath(int[][] matrix) {

        int lip = 0;

        for(int i = 0; i < matrix.length; i++){
            for(int j = 0; j < matrix[0].length; j++){
                lip = Math.max(lip,solve(i,j,Long.MAX_VALUE,matrix));
            }
        }
        return lip;
    }

    private int solve(int i, int j, long prev, int[][] matrix){
        if(i<0 || j<0 || i>=matrix.length || j>=matrix[0].length){
            return 0;
        }
       
        if(matrix[i][j] >= prev){
           return 0;
        } 
         int left = 0, right = 0, top = 0, down = 0;
            left = 1 + solve(i,j-1,matrix[i][j],matrix);
            top  = 1 + solve(i-1,j,matrix[i][j],matrix);
            right= 1 + solve(i,j+1,matrix[i][j],matrix);
            down = 1 + solve(i+1,j,matrix[i][j],matrix);
        
        return Math.max(Math.max(left,right),Math.max(top,down));
    }
}
