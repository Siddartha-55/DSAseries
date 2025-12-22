class Solution {
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> allSols = new ArrayList<>();

        recursive(candidates, target, 0, new ArrayList<>(), allSols);
        return allSols;
    }
    public void recursive(int[] candidates, int target, int i, List<Integer> sol, List<List<Integer>> allSols){
        if(target == 0){
            allSols.add(new ArrayList<>(sol));
            return;
        }
        if(target < 0 || i == candidates.length){
            return;
        }

        sol.add(candidates[i]);
        recursive(candidates, target - candidates[i], i, sol, allSols);

        sol.remove(sol.size() - 1);
        recursive(candidates, target, i + 1, sol, allSols);
    }
}