class Solution {
    public int minSpeedOnTime(int[] dist, double hour) {
        int n = dist.length;
        if (hour <= n - 1) {
            return -1;
        }

        int left = 1;
        int right = 10_000_000;
        int ans = -1;

        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (canArrive(dist, hour, mid)) {
                ans = mid;
                right = mid - 1;
            } else {
                left = mid + 1;
            }
        }

        return ans;
    }

    private boolean canArrive(int[] dist, double hour, int speed) {
        double totalTime = 0.0;
        int n = dist.length;

        for (int i = 0; i < n - 1; i++) {
            totalTime += (dist[i] + speed - 1) / speed;
        }
        totalTime += (double) dist[n - 1] / speed;

        return totalTime <= hour;
    }
}
