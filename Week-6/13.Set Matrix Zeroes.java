class Solution {
    public void setZeroes(int[][] matrix) {
        int m = matrix.length;
        int n = matrix[0].length;
        boolean col0Zero = false;

        // 1. Record zero rows and columns in row 0 and col 0
        for (int i = 0; i < m; i++) {
            if (matrix[i][0] == 0) {
                col0Zero = true;
            }
            for (int j = 1; j < n; j++) {
                if (matrix[i][j] == 0) {
                    matrix[i][0] = 0;
                    matrix[0][j] = 0;
                }
            }
        }

        // 2. Zero out cells using the markers (reverse order protects row 0)
        for (int i = m - 1; i >= 0; i--) {
            for (int j = n - 1; j >= 1; j--) {
                if (matrix[i][0] == 0 || matrix[0][j] == 0) {
                    matrix[i][j] = 0;
                }
            }
            if (col0Zero) {
                matrix[i][0] = 0;
            }
        }
    }
}
