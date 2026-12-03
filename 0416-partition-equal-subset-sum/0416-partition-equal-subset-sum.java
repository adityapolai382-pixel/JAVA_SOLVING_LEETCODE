
class Solution {
    public boolean canPartition(int[] nums) {

        int sum = 0;

        for (int i = 0; i < nums.length; i++) {
            sum += nums[i];
        }

        // Odd sum cannot be divided equally
        if (sum % 2 != 0) {
            return false;
        }

        int target = sum / 2;

        // dp[j] means sum j is possible
        boolean[] dp = new boolean[target + 1];

        dp[0] = true;

        for (int i = 0; i < nums.length; i++) {

            // Traverse backwards to use each element only once
            for (int j = target; j >= nums[i]; j--) {

                dp[j] = dp[j] || dp[j - nums[i]];
            }
        }

        return dp[target];
    }
}
