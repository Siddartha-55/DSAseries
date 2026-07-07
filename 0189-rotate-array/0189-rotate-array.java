class Solution {
    public void rotate(int[] nums, int k) {
        int[] temp = new int[k];
        int n = nums.length;
        int K = k % n;
        for(int i=n-K;i<n;i++){
            temp[i-(n-K)] = nums[i];
        }
        for(int i=n-K-1;i>=0;i--){
            nums[i+K] = nums[i];
        }
        for(int i=0;i<K;i++){
            nums[i] = temp[i];
        }
    }
}