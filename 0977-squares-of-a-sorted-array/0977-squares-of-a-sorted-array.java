class Solution {
    public int[] sortedSquares(int[] nums) {
        int left = 0, right = nums.length - 1;
        int[] sol = new int[nums.length];
        for(int i=nums.length-1;i>=0;i--){
            if(nums[right] * nums[right] < nums[left] * nums[left]){
                // System.out.println(nums);
                sol[i] = nums[left] * nums[left];
                // System.out.println(nums[i]);
                left++;
            } else {
                sol[i] = nums[right] * nums[right];
                right--;
            }
        }
        return sol;
    }
}