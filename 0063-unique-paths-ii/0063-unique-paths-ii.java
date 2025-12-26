class Solution {
    public int uniquePathsWithObstacles(int[][] obstacleGrid) {
        int m = obstacleGrid.length, n = obstacleGrid[0].length;
        if(obstacleGrid[0][0] == 1) return 0; 
        if(m == 1 && n == 1) {
            if(obstacleGrid[0][0] == 0){
                return 1;
            } else {
                return 0;
            }
        }
        int[][] dp = new int[m][n];
        for(int i=0;i<m;i++) Arrays.fill(dp[i], -1);
        return helper(obstacleGrid, m-1, n-1, dp);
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