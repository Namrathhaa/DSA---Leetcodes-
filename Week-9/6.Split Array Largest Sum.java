class Solution {
    public int splitArray(int[] nums, int k) {
        long low = 0;
        long high = 0;

        for (int num : nums) {
            if (num > low) {
                low = num;
            }
            high += num;
        }

        while (low < high) {
            long mid = low + (high - low) / 2;
            if (canSplit(nums, k, mid)) {
                high = mid;
            } else {
                low = mid + 1;
            }
        }

        return (int) low;
    }

    private boolean canSplit(int[] nums, int k, long maxSum) {
        int pieces = 1;
        long currentSum = 0;

        for (int num : nums) {
            if (currentSum + num > maxSum) {
                pieces++;
                currentSum = num;
                if (pieces > k) {
                    return false;
                }
            } else {
                currentSum += num;
            }
        }

        return true;
    }
}
