class Solution {
    public int minPathSum(int[][] grid) {
        int m = grid.length, n = grid[0].length;
        int[] dp = new int[n];
        Arrays.fill(dp, -1);
        int temp = 0;
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(i == 0 && j == 0){
                    dp[0] = grid[0][0];
                    temp = grid[0][0];
                } else {
                    int down = Integer.MAX_VALUE, right = Integer.MAX_VALUE;
                    if(i > 0) down = dp[j];
                    if(j > 0) right = temp;
                    temp = grid[i][j] + Math.min(down, right);
                    dp[j] = temp;
                }
            }
        }
        
        return dp[n-1];
    }
    public int helper(int[][] grid, int m, int n, int[][] dp){
        if(m == 0 && n == 0) return grid[0][0];
        if(m < 0 || n < 0) return Integer.MAX_VALUE;
        if(dp[m][n] != -1) return dp[m][n];

        int up = helper(grid, m-1, n, dp);
        int left = helper(grid, m, n-1, dp);

        return dp[m][n] = grid[m][n] + Math.min(up, left);
    }
}