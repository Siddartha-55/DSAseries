class Solution {
    public int removeDuplicates(int[] nums) {
       int uniquePointer = 0;
        for(int i=1;i<nums.length;i++){
            if(nums[uniquePointer] != nums[i]){
                uniquePointer++;
                int temp = nums[i];
                nums[i] = nums[uniquePointer];
                nums[uniquePointer] = temp;
            }
       }
        return uniquePointer+1;
    }
}