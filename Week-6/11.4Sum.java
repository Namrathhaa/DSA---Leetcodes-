import java.util.*;

class Solution {
    public List<List<Integer>> fourSum(int[] nums, int target) {
        List<List<Integer>> result = new ArrayList<>();
        int n = nums.length;
        if (n < 4) {
            return result;
        }

        Arrays.sort(nums);
        long targetLong = target;

        for (int i = 0; i < n - 3; i++) {
            if (i > 0 && nums[i] == nums[i - 1]) {
                continue;
            }

            long minWithI = (long) nums[i] + nums[i + 1] + nums[i + 2] + nums[i + 3];
            if (minWithI > targetLong) {
                break;
            }

            long maxWithI = (long) nums[i] + nums[n - 3] + nums[n - 2] + nums[n - 1];
            if (maxWithI < targetLong) {
                continue;
            }

            for (int j = i + 1; j < n - 2; j++) {
                if (j > i + 1 && nums[j] == nums[j - 1]) {
                    continue;
                }

                long minWithIJ = (long) nums[i] + nums[j] + nums[j + 1] + nums[j + 2];
                if (minWithIJ > targetLong) {
                    break;
                }

                long maxWithIJ = (long) nums[i] + nums[j] + nums[n - 2] + nums[n - 1];
                if (maxWithIJ < targetLong) {
                    continue;
                }

                int left = j + 1;
                int right = n - 1;

                while (left < right) {
                    long sum = (long) nums[i] + nums[j] + nums[left] + nums[right];

                    if (sum == targetLong) {
                        result.add(Arrays.asList(nums[i], nums[j], nums[left], nums[right]));
                        left++;
                        right--;

                        while (left < right && nums[left] == nums[left - 1]) {
                            left++;
                        }
                        while (left < right && nums[right] == nums[right + 1]) {
                            right--;
                        }
                    } else if (sum < targetLong) {
                        left++;
                    } else {
                        right--;
                    }
                }
            }
        }

        return result;
    }
}
