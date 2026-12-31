class Solution {
    public int smallestDivisor(int[] nums, int threshold) {
        int left = 1;
        int right = 1;
        for (int num : nums) {
            if (num > right) {
                right = num;
            }
        }

        while (left < right) {
            int mid = left + (right - left) / 2;
            if (computeSum(nums, mid) <= threshold) {
                right = mid; // try a smaller divisor
            } else {
                left = mid + 1; // need a larger divisor
            }
        }

        return left;
    }

    private int computeSum(int[] nums, int divisor) {
        int sum = 0;
        for (int num : nums) {
            sum += (num + divisor - 1) / divisor;
        }
        return sum;
    }
}
