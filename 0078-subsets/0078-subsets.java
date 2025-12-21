class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> set = new ArrayList<>();

        recursive(nums, 0, ans, set);
        return ans;
    }
    public void recursive(int[] nums, int i, List<List<Integer>> ans, List<Integer> set){
        if(i == nums.length){
            ans.add(new ArrayList<>(set));
            return;
        }

        set.add(nums[i]);
        recursive(nums, i+1, ans, set);

        set.remove(set.size() - 1);
        recursive(nums, i+1, ans, set);


    }
}