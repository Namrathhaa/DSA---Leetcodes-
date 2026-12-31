class Solution {
    public int minimizedMaximum(int n, int[] quantities) {
        int low = 1;
        int high = 0;
        for (int q : quantities) {
            if (q > high) {
                high = q;
            }
        }

        int ans = high;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            if (canDistribute(n, quantities, mid)) {
                ans = mid;
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }
        return ans;
    }

    private boolean canDistribute(int n, int[] quantities, int maxPerStore) {
        long storesNeeded = 0;
        for (int q : quantities) {
            storesNeeded += (q + maxPerStore - 1L) / maxPerStore;
            if (storesNeeded > n) {
                return false;
            }
        }
        return true;
    }
}
