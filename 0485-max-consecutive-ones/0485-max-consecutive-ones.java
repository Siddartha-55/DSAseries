class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int onesCount = 0;
        int maxOnes = 0;
        for(int i=0;i<nums.length;i++){
            if(nums[i] == 1){
                onesCount++;
            } else {
                maxOnes = Math.max(maxOnes, onesCount);
                onesCount = 0;
            }
        }
        maxOnes = Math.max(maxOnes, onesCount);
        return maxOnes;
    }
}