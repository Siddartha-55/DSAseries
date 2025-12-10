class Solution {
    public int missingNumber(int[] nums) {
        int sum = 0;
        for(int num: nums){
            sum += num;
        }
        int totalSum = nums.length * (nums.length+1) / 2;
        System.out.println(totalSum);
        return totalSum - sum;
        
    }
}