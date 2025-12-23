class Solution {
    public int rob(int[] nums) {
        int prev = nums[0];
        int prev2 = 0;

        for(int i=1;i<nums.length;i++){
            int pick = nums[i] + prev2;
            int unpick = prev;
            int cur = Math.max(pick, unpick);
            
            prev2 = prev;
            prev = cur;
        }

        return prev;
    }
}