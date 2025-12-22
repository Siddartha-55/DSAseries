class Solution {
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        List<List<Integer>> allSols = new ArrayList<>();
        List<Integer> sol = new ArrayList<>();
        Arrays.sort(candidates);

        recursive(candidates, target, 0, sol, allSols);
        return allSols;
    }
    public void recursive(int[] candidates, int target, int i, List<Integer> sol, List<List<Integer>> allSols){
        if(target == 0){
            allSols.add(new ArrayList<>(sol));
            return;
        }
        if(i == candidates.length || target < 0){
            return;
        }

        sol.add(candidates[i]);
        recursive(candidates, target - candidates[i], i+1, sol, allSols);

        int idx = i + 1;
        while(idx < candidates.length && candidates[idx] == candidates[idx - 1]) idx++;

        sol.remove(sol.size() - 1);
        recursive(candidates, target, idx, sol, allSols);

        
    }
}