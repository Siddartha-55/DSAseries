class Solution {
    public int smallestDivisor(int[] nums, int threshold) {
        int low = 1, high = nums[0];
        for(int i=0;i<nums.length;i++){
            high = Math.max(high, nums[i]);
        }
        while(low <= high){
            int mid = (low + high) / 2;
            int sums = 0;
            for(int i=0;i<nums.length;i++){
                sums += Math.ceil((double)nums[i] / (double)mid);
            }
            if(sums <= threshold){
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }
        return low;
    }
}