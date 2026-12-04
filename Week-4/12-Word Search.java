class Solution {
    private static final int[][] DIRS = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};

    public boolean exist(char[][] board, String word) {
        int m = board.length;
        int n = board[0].length;
        int len = word.length();

        if (m * n < len) {
            return false;
        }

        int[] boardCount = new int[128];
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                boardCount[board[i][j]]++;
            }
        }

        int[] wordCount = new int[128];
        for (int k = 0; k < len; k++) {
            char c = word.charAt(k);
            wordCount[c]++;
            if (wordCount[c] > boardCount[c]) {
                return false;
            }
        }

        String searchWord = word;
        if (boardCount[word.charAt(len - 1)] < boardCount[word.charAt(0)]) {
            searchWord = new StringBuilder(word).reverse().toString();
        }

        char[] target = searchWord.toCharArray();
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (board[i][j] == target[0] && dfs(board, target, i, j, 0, m, n)) {
                    return true;
                }
            }
        }

        return false;
    }

    private boolean dfs(char[][] board, char[] target, int r, int c, int idx, int m, int n) {
        if (idx == target.length - 1) {
            return true;
        }

        char saved = board[r][c];
        board[r][c] = '#'; // Temporarily mark cell as visited

        for (int[] dir : DIRS) {
            int nr = r + dir[0];
            int nc = c + dir[1];
            if (nr >= 0 && nr < m && nc >= 0 && nc < n && board[nr][nc] == target[idx + 1]) {
                if (dfs(board, target, nr, nc, idx + 1, m, n)) {
                    board[r][c] = saved;
                    return true;
                }
            }
        }

        board[r][c] = saved; // Restore cell on backtrack
        return false;
    }
}
