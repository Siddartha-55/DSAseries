class Solution {
    public int majorityElement(int[] nums) {
        if(nums.length == 1) return nums[0];
        HashMap<Integer, Integer> map = new HashMap<>();
        int sol = 0, count = 0;
        for(int i=0;i<nums.length;i++){
            if(count == 0){
                sol = nums[i];
            }
            if(sol == nums[i]){
                count++;
            } else {
                count--;
            }
        }
        return sol;
    }
}