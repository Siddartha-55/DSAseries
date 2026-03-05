class Solution {
    public void moveZeroes(int[] nums) {
        int i = 0;
        for(int num=0;num<nums.length;num++){
            if(nums[num] != 0){
                int temp = nums[num];
                nums[num] = 0;
                nums[i] = temp;
                i++;
            }
        }
        
    }
}