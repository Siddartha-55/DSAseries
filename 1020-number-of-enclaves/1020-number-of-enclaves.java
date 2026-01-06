class Solution {
    public int numEnclaves(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        if(n <= 2 || m <= 2) return 0;
        int[][] visited = new int[m][n];
        int count = 0;
        for(int i=0;i<m;i++){
            Arrays.fill(visited[0], 0);
        }
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(i == 0 || j == 0 || i == m-1 || j == n-1){
                    if(grid[i][j] == 1 && visited[i][j] != 1){
                        dfs(grid, visited, i, j);
                    }
                }
            }
        }
        for(int i=1;i<m-1;i++){
            for(int j=1;j<n-1;j++){
                if(grid[i][j] == 1 && visited[i][j] != 1){
                    count++;
                }
                // System.out.print(visited[i][j] + " ");
            }
            // System.out.println();
        }
        return count;
    }
    public void dfs(int[][] grid, int[][] visited, int i, int j){
        int m = grid.length;
        int n = grid[0].length;

        visited[i][j] = 1;
        if(i > 0 && grid[i-1][j] == 1 && visited[i-1][j] != 1){
            dfs(grid, visited, i-1, j);
        }
        if(i < m-1 && grid[i+1][j] == 1 && visited[i+1][j] != 1){
            dfs(grid, visited, i+1, j);
        }
        if(j > 0 && grid[i][j-1] == 1 && visited[i][j-1] != 1){
            dfs(grid, visited, i, j-1);
        }
        if(j < n-1 && grid[i][j+1] == 1 && visited[i][j+1] != 1){
            dfs(grid, visited, i, j+1);
        }
    }
}