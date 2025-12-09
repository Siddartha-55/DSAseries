class Solution {
    public void rotate(int[] nums, int k) {
        if(nums.length == 1) return;
        k = k % nums.length;
        int rotations = nums.length - k;
        recursive(0, nums, rotations-1);
        recursive(rotations, nums, nums.length-1);
        recursive(0, nums, nums.length-1);
        
    }
    public void recursive(int i, int[] nums, int j){
        if(i > j){
            return;
        }

        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
        recursive(i+1, nums, j-1);
    }
}