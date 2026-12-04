import java.util.Arrays;

class Solution {
    public int coinChange(int[] coins, int amount) {
        if (amount == 0) {
            return 0;
        }

        int impossible = amount + 1;
        int[] dp = new int[amount + 1];
        Arrays.fill(dp, impossible);
        dp[0] = 0;

        for (int currAmount = 1; currAmount <= amount; currAmount++) {
            for (int coin : coins) {
                if (coin <= currAmount && dp[currAmount - coin] != impossible) {
                    dp[currAmount] = Math.min(dp[currAmount], dp[currAmount - coin] + 1);
                }
            }
        }

        return dp[amount] == impossible ? -1 : dp[amount];
    }
}
