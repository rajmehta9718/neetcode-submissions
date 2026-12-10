class Solution {
    public void solve(char[][] board) {
        if (board == null || board.length == 0) return;

        int rows = board.length, cols = board[0].length;

        // Step 1: Mark all 'O's connected to borders with a temporary symbol (e.g., '#')
        for (int i = 0; i < rows; i++) {
            dfs(board, i, 0);             // left border
            dfs(board, i, cols - 1);      // right border
        }
        for (int j = 0; j < cols; j++) {
            dfs(board, 0, j);             // top border
            dfs(board, rows - 1, j);      // bottom border
        }

        // Step 2: Flip the rest 'O' to 'X' and '#' back to 'O'
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (board[i][j] == 'O') board[i][j] = 'X';
                if (board[i][j] == '#') board[i][j] = 'O';
            }
        }
    }

    private void dfs(char[][] board, int i, int j) {
        if (i < 0 || j < 0 || i >= board.length || j >= board[0].length || board[i][j] != 'O')
            return;

        board[i][j] = '#';  // mark as safe
        dfs(board, i + 1, j);
        dfs(board, i - 1, j);
        dfs(board, i, j + 1);
        dfs(board, i, j - 1);
    }
}
