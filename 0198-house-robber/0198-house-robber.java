class Solution {
    public int rob(int[] nums) {
        int[] dp = new int[nums.length];
        Arrays.fill(dp, -1);

        int first = helper(nums, dp, nums.length - 1);
        int second = helper(nums, dp, nums.length - 2);
        return Math.max(first, second);
    }
    public int helper(int[] nums, int[] dp, int n){
        if(n < 0) return 0;
        if(dp[n] != -1) return dp[n];

        return dp[n] = nums[n] + Math.max(helper(nums, dp, n-2), helper(nums, dp, n-3));
    }
}