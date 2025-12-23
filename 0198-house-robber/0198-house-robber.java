class Solution {
    public int rob(int[] nums) {
        int[] dp = new int[nums.length];
        Arrays.fill(dp, -1);
        // dp[0] = nums[0];

        // for(int i=1;i<nums.length - 3;i++){
        //     dp[i] = nums[i] + Math.max(nums[i+2], nums[i+3]);
        // }

        // int first = helper(nums, dp, nums.length - 1);
        // int second = helper(nums, dp, nums.length - 2);
        return helper(nums, dp, nums.length - 1);
    }
    public int helper(int[] nums, int[] dp, int n){
        if(n < 0) return 0;
        if(n == 0) return nums[n];
        if(dp[n] != -1) return dp[n];

        int pick = nums[n] + helper(nums, dp, n-2);
        int unpick = helper(nums, dp, n-1);

        return dp[n] = Math.max(pick, unpick);
    }
}