class Solution {
    public int canCompleteCircuit(int[] gas, int[] cost) {
        
        int totalGas = 0;
        int totalCost = 0;
        int possibleIndex = 0;
        int curGas = 0;
        for(int i=0;i<gas.length;i++){
            totalGas += gas[i];
            totalCost += cost[i];
            curGas = curGas + gas[i] - cost[i];
            if(curGas < 0){
                possibleIndex = i + 1;
                curGas = 0;
            }
        }
        return totalGas < totalCost ? -1 : possibleIndex;
    }
}