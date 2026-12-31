class Solution {
    public int minimumSize(int[] nums, int maxOperations) {
        int left = 1;
        int right = 0;
        for (int num : nums) {
            if (num > right) {
                right = num;
            }
        }

        while (left < right) {
            int mid = left + (right - left) / 2;
            if (canAchieve(nums, maxOperations, mid)) {
                right = mid;
            } else {
                left = mid + 1;
            }
        }
        return left;
    }

    private boolean canAchieve(int[] nums, int maxOperations, int penalty) {
        long operations = 0;
        for (int num : nums) {
            if (num > penalty) {
                operations += (num - 1) / penalty;
                if (operations > maxOperations) {
                    return false;
                }
            }
        }
        return true;
    }
}
