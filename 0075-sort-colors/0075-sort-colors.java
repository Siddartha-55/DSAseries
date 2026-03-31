class Solution {
    public void sortColors(int[] nums) {
        int swapIdx = 0;
        int iterator = 0;
        for(int i=0;i<nums.length;i++){
            if(nums[i] == 0){
                int temp = nums[i];
                nums[i] = nums[swapIdx];
                nums[swapIdx] = temp;
                swapIdx++;
            }
        }
        for(int i=swapIdx;i<nums.length;i++){
            if(nums[i] == 1){
                int temp = nums[i];
                nums[i] = nums[swapIdx];
                nums[swapIdx] = temp;
                swapIdx++;
            }
        }
    }
}