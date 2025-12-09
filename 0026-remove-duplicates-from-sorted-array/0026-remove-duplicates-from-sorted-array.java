class Solution {
    public int removeDuplicates(int[] nums) {
        int uniquePointer=0;
        for(int i=1;i<nums.length;i++){
            if(nums[uniquePointer] != nums[i]){
                uniquePointer++;
                nums[uniquePointer] = nums[i];
            }
        }
        return uniquePointer+1;
    }
}