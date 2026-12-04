class Solution {
    public List<List<String>> solveNQueens(int n) {
        List<List<String>> solutions = new ArrayList<>();
        char[][] board = new char[n][n];
        for(char[] row:board) {
            Arrays.fill(row, '.');
        }
        boolean[] cols = new boolean[n];
        boolean[] mainDiag = new boolean[2*n-1];
        boolean[] antiDiag = new boolean[2*n-1];
        backtrack(0, n, board, cols, mainDiag, antiDiag, solutions);
        return solutions;
    }
    private void backtrack(
        int row,
        int n,
        char[][] board,
        boolean[] cols,
        boolean[] mainDiag,
        boolean[] antiDiag,
        List<List<String>> solutions
    ) {
        if(row==n) {
            solutions.add(formatBoard(board));
            return;
        }
        for(int col=0; col<n; col++) {
            int mainIdx = row - col + n - 1;
            int antiIdx = row + col;
            if(cols[col] || mainDiag[mainIdx] || antiDiag[antiIdx]) {
                continue;
            }
            board[row][col] = 'Q';
            cols[col] = true;
            mainDiag[mainIdx] = true;
            antiDiag[antiIdx] = true;
            backtrack(row+1, n, board, cols, mainDiag, antiDiag, solutions);
            board[row][col] = '.';
            cols[col] = false;
            mainDiag[mainIdx] = false;
            antiDiag[antiIdx] = false;
        }
    }
    private List<String> formatBoard(char[][] board) {
        List<String> formatted = new ArrayList<>(board.length);
        for(char[] row:board) {
            formatted.add(new String(row));
        }
        return formatted;
    }
}
