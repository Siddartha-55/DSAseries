class Solution {
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        List<List<Integer>> allSubSets = new ArrayList<>();
        List<Integer> set = new ArrayList<>();
        Arrays.sort(nums);

        recursive(nums, 0, set, allSubSets);
        return allSubSets;
    }
    public void recursive(int[] nums, int i, List<Integer> set, List<List<Integer>> allSubSets){
        if(i == nums.length){
            if(!allSubSets.contains(new ArrayList<>(set))){
                allSubSets.add(new ArrayList<>(set));
            }
            return;
        }

        set.add(nums[i]);
        recursive(nums, i+1, set, allSubSets);

        set.remove(set.size() - 1);
        int idx = i + 1;
        while(idx < nums.length && nums[idx] == nums[idx - 1]) idx++;
        recursive(nums, idx, set, allSubSets);
    }
}