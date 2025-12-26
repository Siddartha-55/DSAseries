class Solution {
    public int minimumTotal(List<List<Integer>> triangle) {
        int m = triangle.size();
        int[] dp = new int[triangle.size()];
        for(int i=0;i<triangle.get(m - 1).size();i++){
            dp[i] = triangle.get(m-1).get(i);
        }
        for(int i=m-2;i>=0;i--){
            for(int j=0;j<=i;j++){
                int up = triangle.get(i).get(j) + dp[j];
                int dig = triangle.get(i).get(j) + dp[j+1];
                dp[j] = Math.min(up, dig);
            }
        }
        return dp[0];
    }
}