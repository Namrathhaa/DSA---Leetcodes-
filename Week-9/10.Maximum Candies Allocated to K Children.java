class Solution {
    public int maximumCandies(int[] candies, long k) {
        long total = 0;
        int maxPile = 0;
        for (int c : candies) {
            total += c;
            if (c > maxPile) {
                maxPile = c;
            }
        }

        if (total < k) {
            return 0;
        }

        int low = 1;
        int high = maxPile;
        int ans = 0;

        while (low <= high) {
            int mid = low + (high - low) / 2;
            if (canAllocate(candies, k, mid)) {
                ans = mid;
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }

        return ans;
    }

    private boolean canAllocate(int[] candies, long k, int perChild) {
        long childrenCount = 0;
        for (int pile : candies) {
            childrenCount += pile / perChild;
            if (childrenCount >= k) {
                return true;
            }
        }
        return false;
    }
}
