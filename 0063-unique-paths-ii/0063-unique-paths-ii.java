class Solution {
    public int uniquePathsWithObstacles(int[][] obstacleGrid) {
        int m = obstacleGrid.length, n = obstacleGrid[0].length;
        if(obstacleGrid[0][0] == 1) return 0; 
        if(m == 1 && n == 1) return 1;
        int[] dp = new int[n];
        Arrays.fill(dp, -1);

        int temp = 0;
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(i == 0 && j == 0){
                    dp[0] = 1;
                    temp = 1;
                } else if(obstacleGrid[i][j] == 1){
                    dp[j] = 0;
                    temp = 0;
                    continue;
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
    public int helper(int[][] grid, int m, int n, int[][] dp){
        if(m == 0 && n == 0) return 1;
        if(m < 0 || n < 0) return 0;
        if(dp[m][n] != -1) return dp[m][n];
        if(grid[m][n] == 1) return 0;

        int up = helper(grid, m-1, n, dp);
        int left = helper(grid, m, n-1, dp);
        // System.out.println(up + " " + left + " " + m + " " + n);

        return dp[m][n] = up + left;
    }
}