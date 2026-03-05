class Solution {
    public int majorityElement(int[] nums) {
        if(nums.length == 1) return nums[0];
        HashMap<Integer, Integer> map = new HashMap<>();
        int sol = -1, maxCount = 0;
        for(int i=0;i<nums.length;i++){
            if(map.containsKey(nums[i])){
                map.put(nums[i], map.get(nums[i]) + 1);
                if(map.get(nums[i]) > maxCount){
                    maxCount = map.get(nums[i]);
                    sol = nums[i];
                }
            } else {
                map.put(nums[i], 1);
            }
        }
        return sol;
    }
}