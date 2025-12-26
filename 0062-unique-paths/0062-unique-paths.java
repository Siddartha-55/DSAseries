class Solution {
    public int uniquePaths(int m, int n) {
        int[] dp = new int[n];
        Arrays.fill(dp, 0);
        int temp = 0;
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(i == 0 && j == 0){
                    temp = 1;
                    dp[0] = 1;
                } else {
                    int down = 0, right = 0;
                    if(i > 0) down = dp[j];
                    if(j > 0) right = temp;
                    temp = down + right;
                    dp[j] = temp;
                }
            }
        }
        return dp[n-1];
    }
}