class Solution {
    public boolean check(int[] nums) {
        int first = nums[0];
        int rotated = 0;
        for(int i=0;i<nums.length-1;i++){
            if(rotated == 1){
                if(nums[i] > nums[i+1] || nums[i+1] > first ) return false;
            }
            if(nums[i] > nums[i+1]) {
                if(nums[i+1] <= first) {
                    rotated = 1;
                } else {
                    return false;
                }
            }
        }
        return true;
    }
}