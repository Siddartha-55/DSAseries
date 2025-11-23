class Solution {
    public void swap(int[] nums, int val1, int val2){
        int temp = nums[val1];
        nums[val1] = nums[val2];
        nums[val2] = temp;
    }
    public int partition(int[] nums, int start, int end){
        int idx = start - 1;
        int pivot = nums[end];
        for(int i=start;i<end;i++){
            if(nums[i] < pivot){
                idx++;
                swap(nums, idx, i);
            }
        }
        idx++;
        swap(nums, idx, end);
        return idx;
    }
    public int findKthLargest(int[] nums, int k) {
        int start = 0;
        int end = nums.length - 1;
        while(start <= end) {
            int pivIdx = partition(nums, start, end);
            if(pivIdx == nums.length - k) {
                return nums[pivIdx];
            } else if(pivIdx < nums.length - k) {
                start = pivIdx + 1;
            } else {
                end = pivIdx - 1;
            }
        }
        return 0;
    }
}