class Solution {
    public int removeDuplicates(int[] nums) {
        int uniqueCount = 1;
        int uniqueElement = 0;
        for(int i=1;i<nums.length;i++){
            if(nums[uniqueElement] != nums[i]){
                uniqueCount = 0;
                uniqueElement++;
                nums[uniqueElement] = nums[i];
                uniqueCount++;
            } else if(nums[uniqueElement] == nums[i] && uniqueCount <= 1){
                uniqueCount++;
                uniqueElement++;
                nums[uniqueElement] = nums[i];
            }
        }
        System.out.println(uniqueElement);
        return uniqueElement+1;
    }
}