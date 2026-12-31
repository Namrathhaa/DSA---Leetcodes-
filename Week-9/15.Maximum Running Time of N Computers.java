class Solution {
    public long maxRunTime(int n, int[] batteries) {
        long totalEnergy = 0;
        for (int b : batteries) {
            totalEnergy += b;
        }

        long left = 1;
        long right = totalEnergy / n;
        long ans = 0;

        while (left <= right) {
            long mid = left + (right - left) / 2;
            if (canRun(n, batteries, mid)) {
                ans = mid;
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }

        return ans;
    }

    private boolean canRun(int n, int[] batteries, long targetTime) {
        long targetEnergy = (long) n * targetTime;
        long usableEnergy = 0;

        for (int b : batteries) {
            usableEnergy += Math.min((long) b, targetTime);
            if (usableEnergy >= targetEnergy) {
                return true;
            }
        }

        return false;
    }
}
