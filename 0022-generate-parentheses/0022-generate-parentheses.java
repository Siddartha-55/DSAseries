class Solution {
    public List<String> generateParenthesis(int n) {
        List<String> allSols = new ArrayList<>();
        String sol = "";

        recursive(n, n, sol, allSols);
        return allSols;
    }
    public void recursive(int open, int close, String sol, List<String> allSols){
        if(open == 0 && close == 0){
            allSols.add(sol);
            return;
        }

        if(open > 0){
            recursive(open - 1, close, sol + "(", allSols);
        }
        
        if(close > open){
            recursive(open, close - 1, sol + ")", allSols);

        }

    }
}