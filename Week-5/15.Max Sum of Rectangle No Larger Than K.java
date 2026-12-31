import java.util.TreeSet;

class Solution {
    public int maxSumSubmatrix(int[][] matrix, int k) {
        int rows = matrix.length;
        int cols = matrix[0].length;
        int ans = Integer.MIN_VALUE;

        if (rows > cols) {
            for (int left = 0; left < cols; left++) {
                int[] rowSums = new int[rows];
                for (int right = left; right < cols; right++) {
                    for (int r = 0; r < rows; r++) {
                        rowSums[r] += matrix[r][right];
                    }
                    ans = Math.max(ans, maxSubarrayNoMoreThanK(rowSums, k));
                    if (ans == k) {
                        return k;
                    }
                }
            }
        } else {
            for (int top = 0; top < rows; top++) {
                int[] colSums = new int[cols];
                for (int bottom = top; bottom < rows; bottom++) {
                    for (int c = 0; c < cols; c++) {
                        colSums[c] += matrix[bottom][c];
                    }
                    ans = Math.max(ans, maxSubarrayNoMoreThanK(colSums, k));
                    if (ans == k) {
                        return k;
                    }
                }
            }
        }

        return ans;
    }

    private int maxSubarrayNoMoreThanK(int[] nums, int k) {
        TreeSet<Integer> prefixSums = new TreeSet<>();
        prefixSums.add(0);
        int runningSum = 0;
        int best = Integer.MIN_VALUE;

        for (int num : nums) {
            runningSum += num;
            Integer target = prefixSums.ceiling(runningSum - k);
            if (target != null) {
                best = Math.max(best, runningSum - target);
            }
            prefixSums.add(runningSum);
        }

        return best;
    }
}
