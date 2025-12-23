class Solution {
    public int rob(int[] nums) {
        if(nums.length == 1) return nums[0];
        int[] dp = new int[nums.length];
        Arrays.fill(dp, -1);

        int sol1 = helper(nums, dp, 0, nums.length - 2);
        Arrays.fill(dp, -1);
        int sol2 = helper(nums, dp, 1, nums.length - 1);
        return Math.max(sol1, sol2);
    }
    public int helper(int[] nums, int[] dp, int start, int n){
        if(n == start) return nums[n];
        if(n < start) return 0;
        if(dp[n] != -1) return dp[n];

        int pick = nums[n] + helper(nums, dp, start, n-2);
        int unpick = helper(nums, dp, start, n-1);

        return dp[n] = Math.max(pick, unpick);
    }
}