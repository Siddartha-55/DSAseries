class Solution {
    public int findMin(int[] nums) {
        int min = nums[0];
        int low = 0, high = nums.length - 1;
        while(low <= high){
            int mid = (low + high) / 2;
            if(nums[low] == nums[mid] && nums[mid] == nums[high] && low != mid && mid != high){
                low += 1;
                high -= 1;
                continue;
            }
            if(nums[low] <= nums[mid]){
                System.out.println(nums[low]);
                min = Math.min(min, nums[low]);
                low = mid + 1;
            } else {
                min = Math.min(min, nums[mid]);
                high = mid - 1;
            }
        }
        return min;
    }
}