class Solution {
    public void moveZeroes(int[] nums) {
        if(nums.length == 1 || nums.length == 0) return;
        int pointer = 0;
        for(int i=0;i<nums.length;i++){
            if(nums[pointer] != 0){
                pointer++;
                continue;
            }
            if(nums[i] != 0 && nums[pointer] == 0){
                int temp = nums[i];
                nums[i] = nums[pointer];
                nums[pointer] = temp;
                pointer++;
            }
        }
    }
}