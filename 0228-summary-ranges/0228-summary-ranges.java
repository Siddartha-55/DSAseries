class Solution {
    public List<String> summaryRanges(int[] nums) {
        List<String> sol = new ArrayList<>();
        if(nums.length == 0) return sol;
        int startNum = nums[0];
        int endNum = nums[0];
        for(int i=0;i<nums.length;i++){
            if(endNum != nums[i]){
                if(endNum-1 == startNum){
                    sol.add(String.valueOf(startNum));
                } else {
                    sol.add(String.valueOf(startNum) + "->" + String.valueOf(endNum-1));
                }
                startNum = nums[i];
                endNum = nums[i];
            }
            endNum++;
        }
        if(endNum-1 == startNum){
            sol.add(String.valueOf(startNum));
        } else {
            sol.add(String.valueOf(startNum) + "->" + String.valueOf(endNum-1));
        }
        return sol;
    }
}