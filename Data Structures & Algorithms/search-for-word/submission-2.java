class Solution {
    public boolean exist(char[][] board, String word) {
        for(int i = 0; i < board.length; i++){
            for(int j = 0; j < board[i].length; j++){
                if(board[i][j]==word.charAt(0)){
                    boolean found = solve(i,j,board,0,word);
                    if(found){
                        return true;
                    }
                }
            }
        }
        return false;
    }

    private boolean solve(int i, int j, char[][] board, int idx, String word){
        if(i<0 || j<0 || i>=board.length || j>=board[0].length || board[i][j]=='#' || board[i][j]!=word.charAt(idx)){
            return false;
        }
        if(idx == word.length()-1){
            return true;
        }

        char ch = board[i][j];
        board[i][j]='#';

        boolean left = solve(i,j-1,board,idx+1,word);
        boolean right = solve(i,j+1,board,idx+1,word);
        boolean up = solve(i-1,j,board,idx+1,word);
        boolean down = solve(i+1,j,board,idx+1,word);

        board[i][j] = ch;
        return left || right || up || down;
    }
}
