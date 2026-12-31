import java.util.HashMap;
import java.util.Map;

class Solution {
    public int subarraySum(int[] nums, int k) {
        Map<Integer, Integer> prefixCount = new HashMap<>();

        prefixCount.put(0, 1);

        int runningSum = 0;
        int totalSubarrays = 0;

        for (int num : nums) {
            runningSum += num;

            int targetPrefix = runningSum - k;
            totalSubarrays += prefixCount.getOrDefault(targetPrefix, 0);

            prefixCount.put(runningSum, prefixCount.getOrDefault(runningSum, 0) + 1);
        }

        return totalSubarrays;
    }
}
