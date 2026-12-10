class Solution {
    public boolean isValidSudoku(char[][] board) {
        for(char[] row : board){
            Set<Character> set = new HashSet<>();
            for(char ch : row){
                if (ch != '.' && !set.add(ch)) return false;
            }
        }

        for(int i = 0; i < 9; i++){
            Set<Character> set = new HashSet<>();
            for(int j = 0; j < 9; j++){
                if(board[j][i]!='.' && !set.add(board[j][i]))return false;
            }
        }

        for(int i = 0; i < 9; i++){
            if(i!=0 && i!=3 && i!=6)continue;
            for(int j = 0; j < 9; j++){
                if(j!=0 && j!=3 && j!=6)continue;
                Set<Character> set = new HashSet<>();
                for(int x = i; x < (i+3); x++){
                    for(int y = j; y < (j+3); y++){
                        if(board[x][y]!='.' && !set.add(board[x][y]))return false;
                    }
                }
            }
        }
        return true;
    }
}
